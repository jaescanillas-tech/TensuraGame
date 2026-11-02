package dev.game.gui;

import com.badlogic.gdx.Game;
import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.Input;
import com.badlogic.gdx.InputAdapter;
import com.badlogic.gdx.Screen;
import com.badlogic.gdx.graphics.Color;
import com.badlogic.gdx.graphics.GL20;
import com.badlogic.gdx.graphics.OrthographicCamera;
import com.badlogic.gdx.graphics.Texture;
import com.badlogic.gdx.graphics.g2d.BitmapFont;
import com.badlogic.gdx.graphics.g2d.SpriteBatch;
import com.badlogic.gdx.graphics.glutils.ShapeRenderer;
import com.badlogic.gdx.math.Matrix4;
import com.badlogic.gdx.math.Vector3;
import com.badlogic.gdx.utils.viewport.FitViewport;
import com.badlogic.gdx.utils.viewport.Viewport;
import dev.game.modelo.entidades.Jugador;

public class PantallaMapa implements Screen {
    public static final float V_WIDTH = 1280;
    public static final float V_HEIGHT = 720;

    // Dimensiones de las celdas
    private static final float TILE_WIDTH = 96f;
    private static final float TILE_HEIGHT = 48f;
    private static final float GROSOR_SUELO = 22f; // Grosor/profundidad del bloque de tierra

    // Tamaño del mapa (ampliado a 14x14 para probar bien el seguimiento de cámara)
    private static final int COLS = 14;
    private static final int FILAS = 14;

    private final Game juego;
    private final Jugador jugador;

    private Viewport viewport;
    private OrthographicCamera camara;
    private Matrix4 matrizHUD; // Matriz estática para la interfaz fija

    private SpriteBatch batch;
    private ShapeRenderer shapes;
    private BitmapFont font;
    private Texture texturaSlime;

    // Posición del Slime
    private int jugadorCol = 5;
    private int jugadorFila = 5;
    private int pmActuales = 5;
    private final int pmMaximos = 5;

    // Cursor y coordenadas del mouse
    private int hoverCol = -1;
    private int hoverFila = -1;
    private final Vector3 mouseCoords = new Vector3();

    public PantallaMapa(Game juego, Jugador jugador) {
        this.juego = juego;
        this.jugador = jugador;
    }

    @Override
    public void show() {
        camara = new OrthographicCamera();
        viewport = new FitViewport(V_WIDTH, V_HEIGHT, camara);
        matrizHUD = new Matrix4().setToOrtho2D(0, 0, V_WIDTH, V_HEIGHT);

        batch = new SpriteBatch();
        shapes = new ShapeRenderer();
        font = new BitmapFont();
        font.getData().setScale(1.2f);

        // Centrar la cámara de partida exactamente en el Slime
        float inicioSlimeX = (jugadorCol - jugadorFila) * (TILE_WIDTH / 2f);
        float inicioSlimeY = -(jugadorCol + jugadorFila) * (TILE_HEIGHT / 2f);
        camara.position.set(inicioSlimeX, inicioSlimeY, 0);
        camara.update();

        try {
            if (Gdx.files.internal("imagenes/slime.png").exists()) {
                texturaSlime = new Texture(Gdx.files.internal("imagenes/slime.png"));
            }
        } catch (Exception ignored) {}

        configurarControles();
    }

    private void configurarControles() {
        Gdx.input.setInputProcessor(new InputAdapter() {
            @Override
            public boolean touchDown(int screenX, int screenY, int pointer, int button) {
                if (button == Input.Buttons.LEFT) {
                    intentarMoverConMouse();
                    return true;
                }
                return false;
            }

            @Override
            public boolean keyDown(int keycode) {
                if (keycode == Input.Keys.W || keycode == Input.Keys.UP) {
                    intentarPasoWASD(0, -1);
                    return true;
                }
                if (keycode == Input.Keys.S || keycode == Input.Keys.DOWN) {
                    intentarPasoWASD(0, 1);
                    return true;
                }
                if (keycode == Input.Keys.A || keycode == Input.Keys.LEFT) {
                    intentarPasoWASD(-1, 0);
                    return true;
                }
                if (keycode == Input.Keys.D || keycode == Input.Keys.RIGHT) {
                    intentarPasoWASD(1, 0);
                    return true;
                }

                if (keycode == Input.Keys.SPACE) {
                    pmActuales = pmMaximos;
                    return true;
                }
                return false;
            }
        });
    }

    private void intentarPasoWASD(int deltaCol, int deltaFila) {
        if (pmActuales <= 0) return;

        int nuevaCol = jugadorCol + deltaCol;
        int nuevaFila = jugadorFila + deltaFila;

        if (nuevaCol >= 0 && nuevaCol < COLS && nuevaFila >= 0 && nuevaFila < FILAS) {
            jugadorCol = nuevaCol;
            jugadorFila = nuevaFila;
            pmActuales--;
        }
    }

    private void intentarMoverConMouse() {
        if (hoverCol == -1 || hoverFila == -1) return;

        int distancia = Math.abs(hoverCol - jugadorCol) + Math.abs(hoverFila - jugadorFila);

        if (distancia > 0 && distancia <= pmActuales) {
            jugadorCol = hoverCol;
            jugadorFila = hoverFila;
            pmActuales -= distancia;
        }
    }

    private void actualizarCamaraYHover(float delta) {
        // 1. Posición del objetivo (Slime en coordenadas del mundo)
        float objetivoX = (jugadorCol - jugadorFila) * (TILE_WIDTH / 2f);
        float objetivoY = -(jugadorCol + jugadorFila) * (TILE_HEIGHT / 2f);

        // 2. Seguimiento suave de cámara (Lerp / amortiguación)
        // Entre más chico el número (ej 0.05f), más suave y cinematográfico el retraso
        float velocidadSuavizado = 6.0f * delta;
        camara.position.x += (objetivoX - camara.position.x) * Math.min(1f, velocidadSuavizado);
        camara.position.y += (objetivoY - camara.position.y) * Math.min(1f, velocidadSuavizado);
        camara.update();

        // 3. Detectar hover del mouse en coordenadas del mundo (unproject con cámara en movimiento)
        mouseCoords.set(Gdx.input.getX(), Gdx.input.getY(), 0);
        viewport.unproject(mouseCoords);

        float halfW = TILE_WIDTH / 2f;
        float halfH = TILE_HEIGHT / 2f;

        // Inversa tomando (0,0) del mundo relativo
        float c = ((mouseCoords.x / halfW) - (mouseCoords.y / halfH)) / 2f;
        float f = ((-mouseCoords.y / halfH) - (mouseCoords.x / halfW)) / 2f;

        int colFinal = (int) Math.floor(c);
        int filaFinal = (int) Math.floor(f);

        if (colFinal >= 0 && colFinal < COLS && filaFinal >= 0 && filaFinal < FILAS) {
            hoverCol = colFinal;
            hoverFila = filaFinal;
        } else {
            hoverCol = -1;
            hoverFila = -1;
        }
    }

    @Override
    public void render(float delta) {
        actualizarCamaraYHover(delta);

        // Fondo oscuro estilo vacío / mazmorra
        Gdx.gl.glClearColor(0.04f, 0.06f, 0.09f, 1);
        Gdx.gl.glClear(GL20.GL_COLOR_BUFFER_BIT);

        viewport.apply();
        shapes.setProjectionMatrix(camara.combined);
        batch.setProjectionMatrix(camara.combined);

        // =========================================================================
        //  1. DIBUJAR BLOQUES DE SUELO 3D (DE ATRÁS HACIA ADELANTE)
        // =========================================================================
        shapes.begin(ShapeRenderer.ShapeType.Filled);

        for (int c = 0; c < COLS; c++) {
            for (int f = 0; f < FILAS; f++) {
                float px = (c - f) * (TILE_WIDTH / 2f);
                float py = -(c + f) * (TILE_HEIGHT / 2f);

                int distancia = Math.abs(c - jugadorCol) + Math.abs(f - jugadorFila);

                // Determinar color de la cara superior (césped / loseta)
                Color colorSuperior;
                if (c == hoverCol && f == hoverFila) {
                    colorSuperior = new Color(0.95f, 0.85f, 0.25f, 1); // Hover
                } else if (distancia <= pmActuales && distancia > 0) {
                    colorSuperior = new Color(0.25f, 0.70f, 0.35f, 1); // Rango PM
                } else if ((c + f) % 2 == 0) {
                    colorSuperior = new Color(0.20f, 0.26f, 0.34f, 1); // Baldosa clara
                } else {
                    colorSuperior = new Color(0.15f, 0.20f, 0.27f, 1); // Baldosa oscura
                }

                dibujarBloqueSuelo(shapes, px, py, colorSuperior);
            }
        }
        shapes.end();

        // Líneas perimetrales para marcar la loseta
        shapes.begin(ShapeRenderer.ShapeType.Line);
        shapes.setColor(0.08f, 0.11f, 0.16f, 1);
        for (int c = 0; c < COLS; c++) {
            for (int f = 0; f < FILAS; f++) {
                float px = (c - f) * (TILE_WIDTH / 2f);
                float py = -(c + f) * (TILE_HEIGHT / 2f);
                dibujarBordeBloque(shapes, px, py);
            }
        }
        shapes.end();

        // =========================================================================
        //  2. DIBUJAR AL SLIME (COORDENADAS DEL MUNDO)
        // =========================================================================
        float slimePx = (jugadorCol - jugadorFila) * (TILE_WIDTH / 2f);
        float slimePy = -(jugadorCol + jugadorFila) * (TILE_HEIGHT / 2f);

        if (texturaSlime != null) {
            batch.begin();
            batch.draw(texturaSlime, slimePx - 36, slimePy - 8, 72, 72);
            batch.end();
        } else {
            shapes.begin(ShapeRenderer.ShapeType.Filled);
            shapes.setColor(0f, 0.75f, 1f, 1);
            shapes.circle(slimePx, slimePy + 16, 22);
            shapes.end();
        }

        // =========================================================================
        //  3. HUD / INTERFAZ FIJA EN PANTALLA (USA matrizHUD, NO LA CÁMARA)
        // =========================================================================
        batch.setProjectionMatrix(matrizHUD);
        batch.begin();
        font.setColor(Color.WHITE);
        font.draw(batch, "Explorador: " + jugador.getNombre() + " (" + jugador.getRaza() + ")", 40, V_HEIGHT - 35);

        font.setColor(Color.LIME);
        font.draw(batch, "Puntos de Movimiento (PM): " + pmActuales + " / " + pmMaximos, 40, V_HEIGHT - 65);

        font.setColor(Color.LIGHT_GRAY);
        font.draw(batch, "[WASD / Flechas] Caminar   |   [Clic] Ir a casilla   |   [ESPACIO] Pasar Turno", 40, 45);
        batch.end();
    }

    /**
     * Dibuja un bloque con relieve 3D:
     * - Cara superior (rombo)
     * - Cara lateral izquierda (sombra media)
     * - Cara lateral derecha (sombra profunda)
     */
    private void dibujarBloqueSuelo(ShapeRenderer sr, float cx, float cy, Color colorTop) {
        float hw = TILE_WIDTH / 2f;
        float hh = TILE_HEIGHT / 2f;
        float g = GROSOR_SUELO;

        // --- CARA LATERAL IZQUIERDA (Grosor hacia abajo) ---
        sr.setColor(colorTop.r * 0.55f, colorTop.g * 0.55f, colorTop.b * 0.55f, 1f);
        sr.triangle(cx - hw, cy, cx, cy - hh, cx, cy - hh - g);
        sr.triangle(cx - hw, cy, cx, cy - hh - g, cx - hw, cy - g);

        // --- CARA LATERAL DERECHA (Con más sombra) ---
        sr.setColor(colorTop.r * 0.35f, colorTop.g * 0.35f, colorTop.b * 0.35f, 1f);
        sr.triangle(cx, cy - hh, cx + hw, cy, cx + hw, cy - g);
        sr.triangle(cx, cy - hh, cx + hw, cy - g, cx, cy - hh - g);

        // --- CARA SUPERIOR (Superficie donde pisa el Slime) ---
        sr.setColor(colorTop);
        sr.triangle(cx, cy + hh, cx + hw, cy, cx - hw, cy);
        sr.triangle(cx, cy - hh, cx + hw, cy, cx - hw, cy);
    }

    private void dibujarBordeBloque(ShapeRenderer sr, float cx, float cy) {
        float hw = TILE_WIDTH / 2f;
        float hh = TILE_HEIGHT / 2f;
        float g = GROSOR_SUELO;

        // Borde de la superficie superior
        sr.line(cx, cy + hh, cx + hw, cy);
        sr.line(cx + hw, cy, cx, cy - hh);
        sr.line(cx, cy - hh, cx - hw, cy);
        sr.line(cx - hw, cy, cx, cy + hh);

        // Líneas verticales del grosor
        sr.line(cx - hw, cy, cx - hw, cy - g);
        sr.line(cx, cy - hh, cx, cy - hh - g);
        sr.line(cx + hw, cy, cx + hw, cy - g);

        // Base inferior
        sr.line(cx - hw, cy - g, cx, cy - hh - g);
        sr.line(cx, cy - hh - g, cx + hw, cy - g);
    }

    @Override
    public void resize(int width, int height) {
        viewport.update(width, height, false); // Mantiene el centrado de la cámara
    }

    @Override public void pause() {}
    @Override public void resume() {}
    @Override public void hide() {}

    @Override
    public void dispose() {
        batch.dispose();
        shapes.dispose();
        font.dispose();
        if (texturaSlime != null) texturaSlime.dispose();
    }
}
