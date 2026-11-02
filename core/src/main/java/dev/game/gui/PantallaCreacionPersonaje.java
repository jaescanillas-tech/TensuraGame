package dev.game.gui;

import com.badlogic.gdx.Game;
import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.Input;
import com.badlogic.gdx.InputProcessor;
import com.badlogic.gdx.Screen;
import com.badlogic.gdx.graphics.Color;
import com.badlogic.gdx.graphics.GL20;
import com.badlogic.gdx.graphics.Texture;
import com.badlogic.gdx.graphics.g2d.BitmapFont;
import com.badlogic.gdx.graphics.g2d.GlyphLayout;
import com.badlogic.gdx.graphics.g2d.SpriteBatch;
import com.badlogic.gdx.graphics.glutils.ShapeRenderer;
import com.badlogic.gdx.math.Rectangle;
import com.badlogic.gdx.math.Vector3;
import com.badlogic.gdx.utils.viewport.FitViewport;
import com.badlogic.gdx.utils.viewport.Viewport;
import dev.game.modelo.entidades.Jugador;
import dev.game.modelo.enums.Razas;

public class PantallaCreacionPersonaje implements Screen, InputProcessor {
    // Resolución virtual de referencia (siempre se escalará perfecto a cualquier pantalla)
    public static final float V_WIDTH = 1280;
    public static final float V_HEIGHT = 720;

    private final Game juego;
    private Viewport viewport;
    private SpriteBatch batch;
    private ShapeRenderer shapes;
    private BitmapFont font;
    private GlyphLayout layout;

    // Recursos
    private Texture texturaSlime;

    // Modelo de datos
    private final Razas razaSeleccionada = Razas.Slime;
    private final StringBuilder nombreInput = new StringBuilder("Rimuru");
    private Jugador jugadorPreview;

    // Zonas interactivas para clic del Mouse (en coordenadas virtuales)
    private Rectangle btnConfirmar;
    private boolean mouseSobreBoton = false;
    private final Vector3 mouseCoords = new Vector3();

    // Animación del cursor
    private float tiempoCursor = 0;
    private boolean cursorVisible = true;

    public PantallaCreacionPersonaje(Game juego) {
        this.juego = juego;
    }

    @Override
    public void show() {
        viewport = new FitViewport(V_WIDTH, V_HEIGHT);
        batch = new SpriteBatch();
        shapes = new ShapeRenderer();
        font = new BitmapFont(); // Fuente por defecto de LibGDX
        font.getData().setScale(1.4f);
        layout = new GlyphLayout();

        // 1. Cargar la imagen del Slime desde la carpeta assets
        // Pon tu archivo en: assets/imagenes/slime.png (o src/main/resources/imagenes/slime.png)
        if (Gdx.files.internal("imagenes/fondo/prueba/Slime.png").exists()) {
            texturaSlime = new Texture(Gdx.files.internal("imagenes/fondo/prueba/Slime.png"));
        }

        // 2. Modelo de prueba
        jugadorPreview = new Jugador("Rimuru", razaSeleccionada);

        // 3. Botón de confirmar en coordenadas virtuales
        btnConfirmar = new Rectangle(720, 100, 440, 50);

        // Activar el procesador de entrada
        Gdx.input.setInputProcessor(this);
    }

    @Override
    public void render(float delta) {
        // Actualizar temporizador de cursor
        tiempoCursor += delta;
        if (tiempoCursor >= 0.5f) {
            cursorVisible = !cursorVisible;
            tiempoCursor = 0;
        }

        // Actualizar detección de mouse
        mouseCoords.set(Gdx.input.getX(), Gdx.input.getY(), 0);
        viewport.unproject(mouseCoords); // Traduce píxeles de monitor a los 1280x720 virtuales
        mouseSobreBoton = btnConfirmar.contains(mouseCoords.x, mouseCoords.y);

        // Limpiar pantalla
        Gdx.gl.glClearColor(0.04f, 0.06f, 0.1f, 1);
        Gdx.gl.glClear(GL20.GL_COLOR_BUFFER_BIT);

        viewport.apply();
        shapes.setProjectionMatrix(viewport.getCamera().combined);
        batch.setProjectionMatrix(viewport.getCamera().combined);

        // --- 1. DIBUJAR FORMAS Y BARRAS (ShapeRenderer) ---
        shapes.begin(ShapeRenderer.ShapeType.Filled);

        // Marco izquierdo (Retrato del Slime)
        shapes.setColor(0.08f, 0.12f, 0.2f, 1);
        shapes.rect(120, 100, 480, 500);

        // Pedestal / Sombra del Slime
        shapes.setColor(0.1f, 0.4f, 0.7f, 1);
        shapes.circle(360, 230, 120);

        // Marco derecho (Datos y stats)
        shapes.setColor(0.08f, 0.12f, 0.2f, 1);
        shapes.rect(680, 100, 480, 500);

        // Caja de entrada de nombre
        shapes.setColor(0.05f, 0.08f, 0.14f, 1);
        shapes.rect(720, 480, 400, 45);

        // Barras de Stats (Vitalidad, Ataque, Defensa, Suerte)
        dibujarBarraStat(shapes, 720, 390, (float) jugadorPreview.getVidaMax(), 150, Color.FIREBRICK);
        dibujarBarraStat(shapes, 720, 340, (float) jugadorPreview.getAtaqueFisico(), 30, Color.CORAL);
        dibujarBarraStat(shapes, 720, 290, (float) jugadorPreview.getDefensaFisica(), 25, Color.ROYAL);
        dibujarBarraStat(shapes, 720, 240, (float) jugadorPreview.getSuerte(), 25, Color.FOREST);

        // Botón Confirmar
        if (mouseSobreBoton) {
            shapes.setColor(0.2f, 0.6f, 0.9f, 1); // Más claro si pasas el ratón
        } else {
            shapes.setColor(0.12f, 0.35f, 0.65f, 1);
        }
        shapes.rect(btnConfirmar.x, btnConfirmar.y, btnConfirmar.width, btnConfirmar.height);

        shapes.end();

        // --- 2. BORDES Y LÍNEAS DECORATIVAS ---
        shapes.begin(ShapeRenderer.ShapeType.Line);
        shapes.setColor(0.3f, 0.5f, 0.8f, 1);
        shapes.rect(120, 100, 480, 500);
        shapes.rect(680, 100, 480, 500);
        shapes.rect(720, 480, 400, 45);
        shapes.rect(btnConfirmar.x, btnConfirmar.y, btnConfirmar.width, btnConfirmar.height);
        shapes.end();

        // --- 3. DIBUJAR TEXTURAS Y TEXTOS (SpriteBatch) ---
        batch.begin();

        // Título de la pantalla
        font.setColor(Color.WHITE);
        font.draw(batch, "RITUAL DE REENCARNACION", 480, 660);

        // Render del Slime (PNG o silueta)
        if (texturaSlime != null) {
            batch.draw(texturaSlime, 240, 240, 240, 240);
        } else {
            font.setColor(Color.CYAN);
            font.draw(batch, "[ PNG Slime no encontrado ]", 250, 340);
        }

        // Especie bajo la imagen
        font.setColor(Color.GOLD);
        font.draw(batch, "<  " + razaSeleccionada.name() + "  >", 300, 160);

        // Textos del formulario
        font.setColor(Color.LIGHT_GRAY);
        font.draw(batch, "Nombre del Recipiente:", 720, 550);

        // Texto del input con cursor titilante
        font.setColor(Color.WHITE);
        String cursor = cursorVisible ? "|" : "";
        font.draw(batch, nombreInput.toString() + cursor, 735, 510);

        // Etiquetas de stats
        font.setColor(Color.WHITE);
        font.draw(batch, "Vitalidad: " + (int)jugadorPreview.getVidaMax(), 720, 420);
        font.draw(batch, "Ataque: " + (int)jugadorPreview.getAtaqueFisico(), 720, 370);
        font.draw(batch, "Defensa: " + (int)jugadorPreview.getDefensaFisica(), 720, 320);
        font.draw(batch, "Suerte: " + jugadorPreview.getSuerte(), 720, 270);

        // Texto del botón
        font.setColor(Color.WHITE);
        font.draw(batch, "INICIAR AVENTURA [ENTER]", 800, 132);

        batch.end();
    }

    private void dibujarBarraStat(ShapeRenderer shapes, float x, float y, float valor, float max, Color color) {
        float anchoMax = 300;
        // Fondo
        shapes.setColor(0.04f, 0.05f, 0.08f, 1);
        shapes.rect(x, y, anchoMax, 16);

        // Relleno
        shapes.setColor(color);
        float pct = Math.min(1.0f, valor / max);
        shapes.rect(x, y, anchoMax * pct, 16);
    }

    private void confirmar() {
        String nombre = nombreInput.toString().trim();
        if (nombre.isEmpty()) nombre = "Rimuru";

        Jugador jugador = new Jugador(nombre, razaSeleccionada);

        // Cambiar a la pantalla del mapa
        juego.setScreen(new PantallaMapa(juego, jugador));
    }

    @Override
    public void resize(int width, int height) {
        viewport.update(width, height, true);
    }

    // --- MANEJO DE ENTRADAS (InputProcessor) ---
    @Override
    public boolean keyDown(int keycode) {
        if (keycode == Input.Keys.BACKSPACE && nombreInput.length() > 0) {
            nombreInput.deleteCharAt(nombreInput.length() - 1);
            return true;
        }
        if (keycode == Input.Keys.ENTER) {
            confirmar();
            return true;
        }
        return false;
    }

    @Override
    public boolean keyTyped(char character) {
        if ((Character.isLetterOrDigit(character) || character == ' ') && nombreInput.length() < 14) {
            nombreInput.append(character);
            return true;
        }
        return false;
    }

    @Override
    public boolean touchDown(int screenX, int screenY, int pointer, int button) {
        if (button == Input.Buttons.LEFT && mouseSobreBoton) {
            confirmar();
            return true;
        }
        return false;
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

    @Override public boolean keyUp(int keycode) { return false; }
    @Override public boolean touchUp(int screenX, int screenY, int pointer, int button) { return false; }
    @Override public boolean touchCancelled(int screenX, int screenY, int pointer, int button) { return false; }
    @Override public boolean touchDragged(int screenX, int screenY, int pointer) { return false; }
    @Override public boolean mouseMoved(int screenX, int screenY) { return false; }
    @Override public boolean scrolled(float amountX, float amountY) { return false; }
}
