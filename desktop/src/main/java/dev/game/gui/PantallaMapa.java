package dev.game.gui;

import dev.game.modelo.entidades.Jugador;
import javafx.animation.AnimationTimer;
import javafx.scene.Parent;
import javafx.scene.canvas.Canvas;
import javafx.scene.canvas.GraphicsContext;
import javafx.scene.control.Label;
import javafx.scene.image.Image;
import javafx.scene.input.KeyCode;
import javafx.scene.input.MouseButton;
import javafx.scene.input.MouseEvent;
import javafx.scene.layout.StackPane;
import javafx.scene.paint.Color;
import javafx.scene.transform.Affine;

/**
 * Mapa isometrico por casillas.
 *
 * El mapa se dibuja en un Canvas y la interfaz (HUD) son Labels encima.
 * En JavaFX el eje Y crece hacia abajo: sumar a Y baja en la pantalla.
 */
public class PantallaMapa implements Pantalla {

    // Dimensiones de las celdas
    private static final double TILE_WIDTH = 96;
    private static final double TILE_HEIGHT = 48;
    private static final double GROSOR_SUELO = 22; // Grosor/profundidad del bloque de tierra

    // Tamaño del mapa (ampliado a 14x14 para probar bien el seguimiento de cámara)
    private static final int COLS = 14;
    private static final int FILAS = 14;

    private static final Color COLOR_FONDO = Color.color(0.04, 0.06, 0.09);
    private static final Color COLOR_HOVER = Color.color(0.95, 0.85, 0.25);
    private static final Color COLOR_RANGO_PM = Color.color(0.25, 0.70, 0.35);
    private static final Color COLOR_BALDOSA_CLARA = Color.color(0.20, 0.26, 0.34);
    private static final Color COLOR_BALDOSA_OSCURA = Color.color(0.15, 0.20, 0.27);
    private static final Color COLOR_BORDE = Color.color(0.08, 0.11, 0.16);
    private static final Color COLOR_SLIME = Color.color(0, 0.75, 1);

    private final StackPane raiz;
    private final Canvas lienzo = new Canvas();
    private final Label textoPM = new Label();
    private final Image imagenSlime;

    // Posición del Slime
    private int jugadorCol = 5;
    private int jugadorFila = 5;
    private final int pmMaximos = 5;
    private int pmActuales = pmMaximos;

    // Punto del mundo que queda en el centro de la pantalla
    private double camaraX;
    private double camaraY;

    // Casilla bajo el mouse (-1 si no hay ninguna) y posición del mouse en el lienzo
    private int hoverCol = -1;
    private int hoverFila = -1;
    private double mouseX;
    private double mouseY;
    private boolean mouseDentro = false;

    private final AnimationTimer bucle = new AnimationTimer() {
        private long anterior;

        @Override
        public void start() {
            anterior = 0;
            super.start();
        }

        @Override
        public void handle(long ahora) {
            // handle recibe nanosegundos; delta son los segundos desde el cuadro anterior.
            double delta = anterior == 0 ? 0 : (ahora - anterior) / 1_000_000_000.0;
            anterior = ahora;

            actualizarCamara(delta);
            actualizarHover();
            dibujar();
        }
    };

    public PantallaMapa(Jugador jugador) {
        // Se carga al triple del tamaño para que se vea nítida al agrandar la ventana.
        imagenSlime = Recursos.existe(Recursos.SLIME) ? Recursos.imagen(Recursos.SLIME, 216, 216) : null;

        // Centrar la cámara de partida exactamente en el Slime
        camaraX = mundoX(jugadorCol, jugadorFila);
        camaraY = mundoY(jugadorCol, jugadorFila);

        Label explorador = new Label(
            "Explorador: " + jugador.getNombre() + " (" + jugador.getRaza() + ")");
        explorador.relocate(40, 35);
        textoPM.setTextFill(Color.LIMEGREEN);
        textoPM.relocate(40, 65);
        Label ayuda = new Label("[WASD / Flechas] Caminar   |   [Clic] Ir a casilla   |   [ESPACIO] Pasar Turno");
        ayuda.setTextFill(Color.LIGHTGRAY);
        ayuda.relocate(40, GameViewport.WORLD_HEIGHT - 45);
        GameViewport hud = new GameViewport(explorador, textoPM, ayuda);
        hud.setMouseTransparent(true);
        actualizarTextoPM();

        // El lienzo no participa en el layout: su tamaño depende de la ventana y no al revés.
        lienzo.setManaged(false);
        raiz = new StackPane(lienzo, hud);
        raiz.getStyleClass().addAll("pantalla", "pantalla-mapa");
        raiz.widthProperty().addListener(observable -> ajustarLienzo());
        raiz.heightProperty().addListener(observable -> ajustarLienzo());

        configurarMouse();
    }

    /** Agranda el lienzo al tamaño real en pantalla para que el dibujo no se vea borroso. */
    private void ajustarLienzo() {
        double escala = GameViewport.calcularEscala(raiz.getWidth(), raiz.getHeight());
        lienzo.setWidth(GameViewport.WORLD_WIDTH * escala);
        lienzo.setHeight(GameViewport.WORLD_HEIGHT * escala);
        lienzo.relocate((raiz.getWidth() - lienzo.getWidth()) / 2,
            (raiz.getHeight() - lienzo.getHeight()) / 2);
    }

    // --- MANEJO DE ENTRADAS ---

    private void configurarMouse() {
        lienzo.setOnMouseMoved(this::recordarMouse);
        lienzo.setOnMouseDragged(this::recordarMouse);
        lienzo.setOnMouseExited(evento -> mouseDentro = false);
        lienzo.setOnMousePressed(evento -> {
            recordarMouse(evento);
            if (evento.getButton() == MouseButton.PRIMARY) {
                actualizarHover();
                intentarMoverConMouse();
            }
        });
    }

    private void recordarMouse(MouseEvent evento) {
        mouseX = evento.getX();
        mouseY = evento.getY();
        mouseDentro = true;
    }

    @Override
    public boolean alPresionarTecla(KeyCode tecla) {
        switch (tecla) {
            case W, UP -> intentarPasoWASD(0, -1);
            case S, DOWN -> intentarPasoWASD(0, 1);
            case A, LEFT -> intentarPasoWASD(-1, 0);
            case D, RIGHT -> intentarPasoWASD(1, 0);
            case SPACE -> cambiarPM(pmMaximos);
            default -> {
                return false;
            }
        }
        return true;
    }

    private void intentarPasoWASD(int deltaCol, int deltaFila) {
        if (pmActuales <= 0) return;

        int nuevaCol = jugadorCol + deltaCol;
        int nuevaFila = jugadorFila + deltaFila;

        if (estaEnMapa(nuevaCol, nuevaFila)) {
            jugadorCol = nuevaCol;
            jugadorFila = nuevaFila;
            cambiarPM(pmActuales - 1);
        }
    }

    private void intentarMoverConMouse() {
        if (hoverCol == -1 || hoverFila == -1) return;

        int distancia = distanciaAlJugador(hoverCol, hoverFila);

        if (distancia > 0 && distancia <= pmActuales) {
            jugadorCol = hoverCol;
            jugadorFila = hoverFila;
            cambiarPM(pmActuales - distancia);
        }
    }

    private void cambiarPM(int nuevosPM) {
        pmActuales = nuevosPM;
        actualizarTextoPM();
    }

    private void actualizarTextoPM() {
        textoPM.setText("Puntos de Movimiento (PM): " + pmActuales + " / " + pmMaximos);
    }

    // --- COORDENADAS ---

    /** X del mundo donde queda el centro de la cara superior de una casilla. */
    private static double mundoX(int col, int fila) {
        return (col - fila) * (TILE_WIDTH / 2);
    }

    /** Y del mundo donde queda el centro de la cara superior de una casilla. */
    private static double mundoY(int col, int fila) {
        return (col + fila) * (TILE_HEIGHT / 2);
    }

    private static boolean estaEnMapa(int col, int fila) {
        return col >= 0 && col < COLS && fila >= 0 && fila < FILAS;
    }

    private int distanciaAlJugador(int col, int fila) {
        return Math.abs(col - jugadorCol) + Math.abs(fila - jugadorFila);
    }

    private double escala() {
        return lienzo.getWidth() / GameViewport.WORLD_WIDTH;
    }

    private void actualizarCamara(double delta) {
        // Seguimiento suave de cámara (Lerp / amortiguación)
        // Entre más chico el número (ej 0.05), más suave y cinematográfico el retraso
        double suavizado = Math.min(1, 6 * delta);
        camaraX += (mundoX(jugadorCol, jugadorFila) - camaraX) * suavizado;
        camaraY += (mundoY(jugadorCol, jugadorFila) - camaraY) * suavizado;
    }

    /** Detecta la casilla bajo el mouse; se repite en cada cuadro porque la cámara se mueve. */
    private void actualizarHover() {
        hoverCol = -1;
        hoverFila = -1;
        if (!mouseDentro) return;

        // De pixeles del lienzo a coordenadas del mundo
        double x = mouseX / escala() - GameViewport.WORLD_WIDTH / 2 + camaraX;
        double y = mouseY / escala() - GameViewport.WORLD_HEIGHT / 2 + camaraY;

        // Inversa tomando (0,0) del mundo relativo
        double c = (x / (TILE_WIDTH / 2) + y / (TILE_HEIGHT / 2)) / 2;
        double f = (y / (TILE_HEIGHT / 2) - x / (TILE_WIDTH / 2)) / 2;

        // El centro de cada casilla cae en un número entero: la casilla es el entero más cercano.
        int col = (int) Math.round(c);
        int fila = (int) Math.round(f);
        if (estaEnMapa(col, fila)) {
            hoverCol = col;
            hoverFila = fila;
        }
    }

    // --- DIBUJO ---

    private void dibujar() {
        GraphicsContext gc = lienzo.getGraphicsContext2D();

        // Fondo oscuro estilo vacío / mazmorra
        gc.setTransform(new Affine());
        gc.setFill(COLOR_FONDO);
        gc.fillRect(0, 0, lienzo.getWidth(), lienzo.getHeight());

        // Desde aquí se dibuja en coordenadas del mundo, vistas por la cámara
        gc.scale(escala(), escala());
        gc.translate(GameViewport.WORLD_WIDTH / 2 - camaraX, GameViewport.WORLD_HEIGHT / 2 - camaraY);

        // 1. Bloques de suelo 3D (de atrás hacia adelante)
        for (int c = 0; c < COLS; c++) {
            for (int f = 0; f < FILAS; f++) {
                dibujarBloqueSuelo(gc, mundoX(c, f), mundoY(c, f), colorCasilla(c, f));
            }
        }

        // 2. Líneas perimetrales para marcar la loseta (siempre de 1 pixel)
        gc.setStroke(COLOR_BORDE);
        gc.setLineWidth(1 / escala());
        for (int c = 0; c < COLS; c++) {
            for (int f = 0; f < FILAS; f++) {
                dibujarBordeBloque(gc, mundoX(c, f), mundoY(c, f));
            }
        }

        // 3. Slime
        double slimeX = mundoX(jugadorCol, jugadorFila);
        double slimeY = mundoY(jugadorCol, jugadorFila);
        if (imagenSlime != null) {
            gc.drawImage(imagenSlime, slimeX - 36, slimeY - 64, 72, 72);
        } else {
            gc.setFill(COLOR_SLIME);
            gc.fillOval(slimeX - 22, slimeY - 16 - 22, 44, 44);
        }
    }

    /** Color de la cara superior (césped / loseta). */
    private Color colorCasilla(int col, int fila) {
        int distancia = distanciaAlJugador(col, fila);

        if (col == hoverCol && fila == hoverFila) {
            return COLOR_HOVER;
        } else if (distancia > 0 && distancia <= pmActuales) {
            return COLOR_RANGO_PM;
        } else if ((col + fila) % 2 == 0) {
            return COLOR_BALDOSA_CLARA;
        }
        return COLOR_BALDOSA_OSCURA;
    }

    /**
     * Dibuja un bloque con relieve 3D:
     * - Cara lateral izquierda (sombra media)
     * - Cara lateral derecha (sombra profunda)
     * - Cara superior (rombo)
     */
    private void dibujarBloqueSuelo(GraphicsContext gc, double cx, double cy, Color colorSuperior) {
        double hw = TILE_WIDTH / 2;
        double hh = TILE_HEIGHT / 2;
        double g = GROSOR_SUELO;

        gc.setFill(oscurecer(colorSuperior, 0.55));
        gc.fillPolygon(
            new double[]{cx - hw, cx, cx, cx - hw},
            new double[]{cy, cy + hh, cy + hh + g, cy + g}, 4);

        gc.setFill(oscurecer(colorSuperior, 0.35));
        gc.fillPolygon(
            new double[]{cx, cx + hw, cx + hw, cx},
            new double[]{cy + hh, cy, cy + g, cy + hh + g}, 4);

        // Superficie donde pisa el Slime
        gc.setFill(colorSuperior);
        gc.fillPolygon(
            new double[]{cx, cx + hw, cx, cx - hw},
            new double[]{cy - hh, cy, cy + hh, cy}, 4);
    }

    private static Color oscurecer(Color color, double factor) {
        return Color.color(color.getRed() * factor, color.getGreen() * factor, color.getBlue() * factor);
    }

    private void dibujarBordeBloque(GraphicsContext gc, double cx, double cy) {
        double hw = TILE_WIDTH / 2;
        double hh = TILE_HEIGHT / 2;
        double g = GROSOR_SUELO;

        // Borde de la superficie superior
        gc.strokePolygon(
            new double[]{cx, cx + hw, cx, cx - hw},
            new double[]{cy - hh, cy, cy + hh, cy}, 4);

        // Líneas verticales del grosor y base inferior
        gc.strokePolyline(
            new double[]{cx - hw, cx - hw, cx, cx + hw, cx + hw},
            new double[]{cy, cy + g, cy + hh + g, cy + g, cy}, 5);
        gc.strokeLine(cx, cy + hh, cx, cy + hh + g);
    }

    // --- CICLO DE VIDA ---

    @Override
    public Parent getRaiz() {
        return raiz;
    }

    @Override
    public void alMostrar() {
        bucle.start();
    }

    @Override
    public void alOcultar() {
        bucle.stop();
    }
}
