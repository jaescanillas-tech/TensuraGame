package dev.game.gui;

import dev.game.Main;
import dev.game.modelo.entidades.Jugador;
import dev.game.modelo.enums.Razas;
import javafx.geometry.Pos;
import javafx.scene.Node;
import javafx.scene.Parent;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;
import javafx.scene.control.TextFormatter;
import javafx.scene.image.ImageView;
import javafx.scene.input.KeyCode;
import javafx.scene.layout.Pane;
import javafx.scene.layout.Region;
import javafx.scene.layout.VBox;
import javafx.scene.paint.Color;
import javafx.scene.shape.Circle;
import javafx.scene.shape.Rectangle;

public class PantallaCreacionPersonaje implements Pantalla {

    private static final String NOMBRE_POR_DEFECTO = "Rimuru";
    private static final int LARGO_MAXIMO_NOMBRE = 14;
    private static final double ANCHO_FORMULARIO = 400;

    private final Main juego;
    private final GameViewport raiz;
    private final TextField campoNombre;

    // Modelo de datos
    private final Razas razaSeleccionada = Razas.Slime;

    public PantallaCreacionPersonaje(Main juego) {
        this.juego = juego;

        Label titulo = new Label("RITUAL DE REENCARNACION");
        titulo.setAlignment(Pos.CENTER);
        titulo.setPrefWidth(GameViewport.WORLD_WIDTH);
        titulo.relocate(0, 55);

        campoNombre = crearCampoNombre();

        raiz = new GameViewport(titulo, crearRetrato(), crearFormulario());
        raiz.getStyleClass().addAll("pantalla", "pantalla-creacion");
    }

    /** Marco izquierdo: imagen y especie del personaje. */
    private Node crearRetrato() {
        Pane marco = new Pane();
        marco.getStyleClass().add("marco");
        marco.setPrefSize(480, 500);
        marco.relocate(120, 120);

        // Pedestal / sombra del Slime
        Circle pedestal = new Circle(240, 370, 120, Color.color(0.1, 0.4, 0.7));

        Node retrato;
        if (Recursos.existe(Recursos.SLIME)) {
            // Se carga al doble del tamano para que se vea nitida al agrandar la ventana.
            ImageView imagen = new ImageView(Recursos.imagen(Recursos.SLIME, 480, 480));
            imagen.setFitWidth(240);
            imagen.setFitHeight(240);
            retrato = imagen;
        } else {
            Label aviso = new Label("[ PNG Slime no encontrado ]");
            aviso.setTextFill(Color.CYAN);
            retrato = aviso;
        }
        retrato.relocate(120, 120);

        Label especie = new Label("<  " + razaSeleccionada.name() + "  >");
        especie.setTextFill(Color.GOLD);
        especie.setAlignment(Pos.CENTER);
        especie.setPrefWidth(480);
        especie.relocate(0, 435);

        marco.getChildren().addAll(pedestal, retrato, especie);
        return marco;
    }

    /** Marco derecho: nombre, estadisticas y boton de confirmar. */
    private Node crearFormulario() {
        Jugador jugadorPreview = new Jugador(NOMBRE_POR_DEFECTO, razaSeleccionada);

        Label etiquetaNombre = new Label("Nombre del Recipiente:");
        etiquetaNombre.setTextFill(Color.LIGHTGRAY);

        VBox stats = new VBox(12,
            crearStat("Vitalidad: " + (int) jugadorPreview.getVidaMax(),
                jugadorPreview.getVidaMax(), 150, Color.FIREBRICK),
            crearStat("Ataque: " + (int) jugadorPreview.getAtaqueFisico(),
                jugadorPreview.getAtaqueFisico(), 30, Color.CORAL),
            crearStat("Defensa: " + jugadorPreview.getDefensaFisica(),
                jugadorPreview.getDefensaFisica(), 25, Color.ROYALBLUE),
            crearStat("Suerte: " + jugadorPreview.getSuerte(),
                jugadorPreview.getSuerte(), 25, Color.FORESTGREEN));

        Button confirmar = new Button("INICIAR AVENTURA [ENTER]");
        confirmar.getStyleClass().add("boton-confirmar");
        confirmar.setPrefSize(ANCHO_FORMULARIO, 50);
        confirmar.setFocusTraversable(false);
        confirmar.setOnAction(evento -> confirmar());

        VBox formulario = new VBox(25,
            new VBox(6, etiquetaNombre, campoNombre), stats, confirmar);
        formulario.getStyleClass().addAll("marco", "formulario");
        formulario.setPrefSize(480, 500);
        formulario.relocate(680, 120);
        return formulario;
    }

    private TextField crearCampoNombre() {
        TextField campo = new TextField(NOMBRE_POR_DEFECTO);
        campo.setPrefSize(ANCHO_FORMULARIO, 45);
        campo.setMaxWidth(Region.USE_PREF_SIZE);

        // Solo letras, numeros y espacios, hasta el largo maximo.
        campo.setTextFormatter(new TextFormatter<>(cambio -> {
            String nuevo = cambio.getControlNewText();
            boolean valido = nuevo.length() <= LARGO_MAXIMO_NOMBRE
                && nuevo.chars().allMatch(c -> Character.isLetterOrDigit(c) || c == ' ');
            return valido ? cambio : null;
        }));
        return campo;
    }

    private Node crearStat(String texto, double valor, double maximo, Color color) {
        double anchoMaximo = 300;
        double porcentaje = Math.min(1, valor / maximo);

        Rectangle fondo = new Rectangle(anchoMaximo, 16, Color.color(0.04, 0.05, 0.08));
        Rectangle relleno = new Rectangle(anchoMaximo * porcentaje, 16, color);
        return new VBox(3, new Label(texto), new Pane(fondo, relleno));
    }

    private void confirmar() {
        String nombre = campoNombre.getText().trim();
        if (nombre.isEmpty()) {
            nombre = NOMBRE_POR_DEFECTO;
        }

        // Cambiar a la pantalla del mapa
        juego.setScreen(new PantallaMapa(new Jugador(nombre, razaSeleccionada)));
    }

    @Override
    public Parent getRaiz() {
        return raiz;
    }

    @Override
    public void alMostrar() {
        // Al recibir el foco, JavaFX selecciona todo el texto y lo primero que se escriba
        // lo borraria. Con los controles ya preparados, end() deja el cursor al final.
        raiz.applyCss();
        raiz.layout();
        campoNombre.requestFocus();
        campoNombre.end();
    }

    @Override
    public boolean alPresionarTecla(KeyCode tecla) {
        if (tecla == KeyCode.ENTER) {
            confirmar();
            return true;
        }
        return false;
    }
}
