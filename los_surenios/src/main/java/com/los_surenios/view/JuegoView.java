package com.los_surenios.view;

import java.text.NumberFormat;
import java.util.ArrayList;
import java.util.Locale;
import java.util.function.Function;
import java.util.function.ToIntFunction;

import com.los_surenios.controller.JuegoController;
import com.los_surenios.model.JuegoDeMesa;
import com.los_surenios.model.JuegoEstrategia;
import com.los_surenios.model.JuegoFamiliar;
import com.los_surenios.model.JuegoRol;

import javafx.beans.property.ReadOnlyIntegerWrapper;
import javafx.beans.property.ReadOnlyStringWrapper;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.collections.transformation.FilteredList;
import javafx.collections.transformation.SortedList;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Node;
import javafx.scene.Scene;
import javafx.scene.control.Alert;
import javafx.scene.control.Button;
import javafx.scene.control.ButtonType;
import javafx.scene.control.CheckBox;
import javafx.scene.control.ComboBox;
import javafx.scene.control.Label;
import javafx.scene.control.ScrollPane;
import javafx.scene.control.TableCell;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.control.TextArea;
import javafx.scene.control.TextField;
import javafx.scene.layout.BorderPane;
import javafx.scene.layout.HBox;
import javafx.scene.layout.Priority;
import javafx.scene.layout.VBox;

public class JuegoView {
    public Scene crearEscena() {
        configurarTabla();
        configurarFormulario();

        Label titulo = new Label("Los sureños - Prestamos de juegos");
        titulo.setStyle("-fx-font-size: 20px; -fx-font-weight: bold;");
        
        txtBuscar.setPromptText("Buscar por nombre, codigo o editorial.");
        txtBuscar.textProperty().addListener((obs, antes, ahora) -> filtrar(ahora));

        VBox arriba = new VBox(8, titulo, txtBuscar);
        arriba.setPadding(new Insets(6, 12, 6, 12));

        lblEstado.setPadding(new Insets(6, 12, 6 ,12));

        BorderPane raiz = new BorderPane();
        raiz.setTop(arriba);
        raiz.setCenter(tabla);
        raiz.setRight(crearPanelFormulario());
        raiz.setBottom(lblEstado);
        BorderPane.setMargin(tabla, new Insets(0, 0, 0, 12));

        cargar();
        return new Scene(raiz, 1250, 660);
    }

    private static final String FAMILIAR = "Familiar";
    private static final String ESTRATEGIA = "Estrategia";
    private static final String ROL = "Rol";
    private static final NumberFormat FORMATO_PESOS =
            NumberFormat.getIntegerInstance(Locale.forLanguageTag("es-CL"));

    private final JuegoController controller = new JuegoController();
    private final ObservableList<JuegoDeMesa> datos = FXCollections.observableArrayList();
    private final TableView<JuegoDeMesa> tabla = new TableView<>();
    private final Label lblEstado = new Label();

    private void configurarTabla() {
        SortedList<JuegoDeMesa> ordenados = new SortedList<>(filtrados);
        ordenados.comparatorProperty().bind(tabla.comparatorProperty());
        tabla.setItems(ordenados);

        tabla.setPlaceholder(new Label("No hay juegos para mostrar"));

        tabla.getColumns().add(columnaTexto("Codigo", 80, JuegoDeMesa::getCodigo));
        tabla.getColumns().add(columnaTexto("Nombre", 170, JuegoDeMesa::getNombre));
        tabla.getColumns().add(columnaTexto("Tipo", 85, this::tipoDe));
        tabla.getColumns().add(columnaTexto("Editorial", 120, JuegoDeMesa::getEditorial));
        tabla.getColumns().add(columnaTexto("Distribuidora", 120, JuegoDeMesa::getDistribuidora));
        tabla.getColumns().add(columnaMonto("Tarifa diaria", 95, JuegoDeMesa::getTarifaDiaria));
        tabla.getColumns().add(columnaNumero("Dias", 55, JuegoDeMesa::getDiasPrestamo));
        tabla.getColumns().add(columnaTexto("Detalle", 210, this::detalleDe));
        tabla.getColumns().add(columnaMonto("Costo total", 95, JuegoDeMesa::calcularCostoTotalArriendo));

        tabla.getSelectionModel().selectedItemProperty().addListener((obs, antes, ahora) -> {
            seleccionado = ahora;
            cmbTipo.setDisable(ahora != null);
            if (ahora != null) {
                mostrarEnFormulario(ahora);
            }
        });



        
    }

    private TableColumn<JuegoDeMesa, String> columnaTexto(String titulo, double ancho, Function<JuegoDeMesa, String> valor) {
        TableColumn<JuegoDeMesa, String> col = new TableColumn<>(titulo);
        col.setPrefWidth(ancho);
        col.setCellValueFactory(c -> new ReadOnlyStringWrapper(valor.apply(c.getValue())));
        return col; 

    }

    private TableColumn<JuegoDeMesa, Number> columnaNumero(String titulo, double ancho, ToIntFunction<JuegoDeMesa> valor) {
        TableColumn<JuegoDeMesa, Number> col = new TableColumn<>(titulo);
        col.setPrefWidth(ancho);
        col.setCellValueFactory(c -> new ReadOnlyIntegerWrapper(valor.applyAsInt(c.getValue())));
        return col;
    }

    private TableColumn<JuegoDeMesa, Number> columnaMonto(String titulo, double ancho, ToIntFunction<JuegoDeMesa> valor) {
        TableColumn<JuegoDeMesa, Number> col = columnaNumero(titulo, ancho, valor);
        col.setCellFactory(c -> new TableCell<JuegoDeMesa, Number>() {
            @Override
            protected void updateItem(Number item, boolean empty) {
                super.updateItem(item, empty);
                setText(empty || item == null ? null : "$" + FORMATO_PESOS.format(item.longValue()));
            }
        });
        return col;
    }

    private String detalleDe(JuegoDeMesa j) {
        if (j instanceof JuegoFamiliar) {
            JuegoFamiliar f = (JuegoFamiliar) j;
            return f.getCantidadJugadores() + " jugadores desde los" + f.getEdadMinimaRecomendada() + " años";
        } else if (j instanceof JuegoEstrategia) {
            JuegoEstrategia e = (JuegoEstrategia) j;
            return "Complejidad " + e.getNivelComplejidad() + "/10" + (e.isRequiereDados() ? ", usa dados" : "");
        }
        JuegoRol r = (JuegoRol) j;
        return r.getCantidadDados() + " dados, " + r.getCantidadpersonajes() + " personajes";
    }

    private String tipoDe(JuegoDeMesa j) {
        if (j instanceof JuegoFamiliar) {
            return FAMILIAR;
        } else if (j instanceof JuegoEstrategia) {
            return ESTRATEGIA;
        }
        return ROL;
    }

    private void cargar() {
        ArrayList<JuegoDeMesa> lista = controller.obtenerTodos();
        if (lista == null) {
            datos.clear();
            lblEstado.setText("No se pudieron leer los juegos en la base de datos");
        } else {
            datos.setAll(lista);
            lblEstado.setText(lista.size() + "juegos cargados");
        }
    }

    private final FilteredList<JuegoDeMesa> filtrados = new FilteredList<>(datos, j -> true);
    private final TextField txtBuscar = new TextField();

    private void filtrar(String texto) {
        String buscado = texto == null ? "" : texto.trim().toLowerCase();
        filtrados.setPredicate(j -> buscado.isEmpty()
                || j.getNombre().toLowerCase().contains(buscado)
                || j.getCodigo().toLowerCase().contains(buscado)
                || j.getEditorial().toLowerCase().contains(buscado));
    }

    private final TextField txtCodigo = new TextField();
    private final TextField txtNombre = new TextField();
    private final TextField txtEditorial = new TextField();
    private final TextField txtDistribuidora = new TextField();
    private final TextArea txtDescripcion = new TextArea();
    private final TextField txtTarifa = new TextField();
    private final TextField txtDias = new TextField();
    private final ComboBox<String> cmbTipo =
            new ComboBox<>(FXCollections.observableArrayList(FAMILIAR, ESTRATEGIA, ROL));

    private final TextField txtJugadores = new TextField();
    private final TextField txtEdad = new TextField();
    private final TextField txtComplejidad = new TextField();
    private final CheckBox chkDados = new CheckBox("Requiere dados");
    private final TextField txtCantDados = new TextField();
    private final TextField txtPersonajes = new TextField();

    private final HBox filaJugadores = fila("Cant. jugadores", txtJugadores);
    private final HBox filaEdad = fila("Edad minima", txtEdad);
    private final HBox filaComplejidad = fila("Complejidad", txtComplejidad);
    private final HBox filaDados = fila("", chkDados);
    private final HBox filaCantDados = fila("Cant. dados", txtCantDados);
    private final HBox filaPersonajes = fila("Cant. personajes", txtPersonajes);

    private void configurarFormulario () {
        txtDescripcion.setPrefRowCount(3);
        txtDescripcion.setWrapText(true);
        txtTarifa.setPromptText("0 a 10000");
        txtDias.setPromptText("3 a 15");
        txtJugadores.setPromptText("2 a 10");
        txtEdad.setPromptText("2 a 16");
        txtComplejidad.setPromptText("1 a 10");
        txtCantDados.setPromptText("6 a 12");
        txtPersonajes.setPromptText("1 a 5");
        cmbTipo.setMaxWidth(Double.MAX_VALUE);
        cmbTipo.valueProperty().addListener((obs, antes, ahora) -> actualizarCamposPorTipo());
        cmbTipo.setValue(FAMILIAR);
    }

    private ScrollPane crearPanelFormulario() {
        Label lblForm = new Label("Datos del juego");
        lblForm.setStyle("-fx-font.weight: bold;");

        Button btnNuevo = new Button("Nuevo");
        btnNuevo.setOnAction(e -> limpiarFormulario());
        Button btnGuardar = new Button("Guardar");
        btnGuardar.setDefaultButton(true);
        btnGuardar.setOnAction(e -> guardar());
        Button btnEliminar = new Button("Eliminar");
        btnEliminar.setOnAction(e -> eliminar());
        HBox botones = new HBox(8, btnNuevo, btnGuardar, btnEliminar);

        VBox panel = new VBox(10,
            lblForm,
            fila("Tipo", cmbTipo),
            fila("Codigo", txtCodigo),
            fila("Nombre", txtNombre),
            fila("Editorial", txtEditorial),
            fila("Distribuidora", txtDistribuidora),
            fila("Descripcion", txtDescripcion),
            fila("Tarifa diaria", txtTarifa),
            fila("Dias prestamo", txtDias),
            filaJugadores, filaEdad,
            filaComplejidad, filaDados,
            filaCantDados, filaPersonajes,
            botones);
        panel.setPadding(new Insets(12));

        ScrollPane scroll = new ScrollPane(panel);
        scroll.setFitToWidth(true);
        scroll.setPrefWidth(380);
        return scroll;
    }

    private HBox fila(String etiqueta, Node control) {
        Label lbl = new Label(etiqueta);
        lbl.setMinWidth(105);
        HBox caja = new HBox(8, lbl, control);
        caja.setAlignment(Pos.CENTER_LEFT);
        HBox.setHgrow(control, Priority.ALWAYS);
        return caja;
    }

    private void actualizarCamposPorTipo() {
        String tipo = cmbTipo.getValue();
        mostrar(filaJugadores, FAMILIAR.equals(tipo));
        mostrar(filaEdad, FAMILIAR.equals(tipo));
        mostrar(filaComplejidad, ESTRATEGIA.equals(tipo));
        mostrar(filaDados, ESTRATEGIA.equals(tipo));
        mostrar(filaCantDados, ROL.equals(tipo));
        mostrar(filaPersonajes, ROL.equals(tipo));
    }

    private void mostrar(Node nodo, boolean visible) {
        nodo.setVisible(visible);
        nodo.setManaged(visible);
    }

    private void limpiarFormulario() {
        tabla.getSelectionModel().clearSelection();
        seleccionado = null;
        cmbTipo.setDisable(false);

        cmbTipo.setValue(FAMILIAR);
        txtCodigo.clear();
        txtNombre.clear();
        txtEditorial.clear();
        txtDistribuidora.clear();
        txtDescripcion.clear();
        txtTarifa.clear();
        txtDias.clear();
        txtJugadores.clear();
        txtEdad.clear();
        txtComplejidad.clear();
        chkDados.setSelected(false);
        txtCantDados.clear();
        txtPersonajes.clear();
        txtCodigo.requestFocus();

    }

    private JuegoDeMesa seleccionado;

    private void mostrarEnFormulario(JuegoDeMesa j) {
        cmbTipo.setValue(tipoDe(j));
        txtCodigo.setText(j.getCodigo());
        txtNombre.setText(j.getNombre());
        txtEditorial.setText(j.getEditorial());
        txtDistribuidora.setText(j.getDistribuidora());
        txtDescripcion.setText(j.getDescripcion());
        txtTarifa.setText(String.valueOf(j.getTarifaDiaria()));
        txtDias.setText(String.valueOf(j.getDiasPrestamo()));

        if (j instanceof JuegoFamiliar) {
            JuegoFamiliar f = (JuegoFamiliar) j;
            txtJugadores.setText(String.valueOf(f.getCantidadJugadores()));
            txtEdad.setText(String.valueOf(f.getEdadMinimaRecomendada()));
        } else if (j instanceof JuegoEstrategia) {
            JuegoEstrategia e = (JuegoEstrategia) j;
            txtComplejidad.setText(String.valueOf(e.getNivelComplejidad()));
            chkDados.setSelected(e.isRequiereDados()); 
        } else if (j instanceof JuegoRol) {
            JuegoRol r = (JuegoRol) j;
            txtCantDados.setText(String.valueOf(r.getCantidadDados()));
            txtPersonajes.setText(String.valueOf(r.getCantidadpersonajes()));
        }

    }

    private void guardar() {
        String tipo = cmbTipo.getValue().toUpperCase(Locale.ROOT);
        boolean ok;
        if (seleccionado == null) {
            ok = controller.guardarJuego(tipo,
                txt(txtCodigo), txt(txtNombre), txt(txtEditorial), txt(txtDistribuidora), txt(txtDescripcion),
                txt(txtTarifa), txt(txtDias), txt(txtComplejidad), chkDados.isSelected(), txt(txtJugadores),
                txt(txtEdad), txt(txtCantDados), txt(txtPersonajes));
        } else {
            ok = controller.actualizarJuego(seleccionado.getId(), tipo,
                    txt(txtCodigo), txt(txtNombre), txt(txtEditorial), txt(txtDistribuidora),
                    txt(txtDescripcion), txt(txtTarifa), txt(txtDias),
                    txt(txtComplejidad), chkDados.isSelected(), txt(txtJugadores), txt(txtEdad),
                    txt(txtCantDados), txt(txtPersonajes));
        }

        if (ok) {
            boolean eraNuevo = seleccionado == null;
            cargar();
            limpiarFormulario();
            lblEstado.setText(eraNuevo ? "Juego guardado correctamente." : "Juego actualizado correctamente.");
        } else {
            alerta(Alert.AlertType.WARNING,
                "no se pudo guardar el juego.\n\n" + reglasDe(tipo)
                + "\n\n Si los datos estan bien, revise la conexion con la base de datos");
        }
    }

    private String txt(TextField campo) {
        return campo.getText() == null ? "" : campo.getText().trim();
    }

    private String txt(TextArea campo) {
        return campo.getText() == null ? "" : campo.getText().trim();
    }

    private void eliminar() {
        if (seleccionado == null) {
            alerta(Alert.AlertType.INFORMATION, "Selecciona un juego de la tabla.");
            return;
        }
        Alert confirmar = new Alert(Alert.AlertType.CONFIRMATION,
            "¿Eliminar \"" + seleccionado.getNombre() + "\"?");
        confirmar.setHeaderText(null);
        confirmar.showAndWait().ifPresent(respuesta -> {
            if (respuesta == ButtonType.OK) {
                if (controller.borrarJuego(seleccionado.getId())) {
                    cargar();
                    limpiarFormulario();
                    lblEstado.setText("Juego eliminado.");
                } else {
                    alerta(Alert.AlertType.ERROR, "No se pudo eliminar el juego.");
                }
            }
        });
    }

    private String reglasDe(String tipo) {
        String comunes = "Todos los campos son obligatorios. Tarifa diaria: 0 a 10000. Dias de prestamo: 3 a 15.";
        switch (tipo) {
            case "FAMILIAR":
                return comunes + " Cant. jugadores: 2 a 10. Edad minima: 2 a 16";
            case "ESTRATEGIA":
                return comunes + " Complejidad: 1 a 10";
            default:
                return comunes + " Cant. dados: 6 a 12. Cant. personajes: 1 a 5";
        }
    }

    private void alerta(Alert.AlertType tipo, String mensaje) {
        Alert alerta = new Alert(tipo, mensaje);
        alerta.setHeaderText(null);
        alerta.showAndWait();
    }
    
}
