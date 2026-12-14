package com.los_surenios.view;

import java.util.ArrayList;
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
    private String FAMILIAR = "Familiar";
    private String ESTRATEGIA = "Estrategia";
    private String ROL = "Rol";

    private JuegoController controller = new JuegoController();
    private ObservableList<JuegoDeMesa> datos = FXCollections.observableArrayList();
    private TableView<JuegoDeMesa> tabla = new TableView<>();
    private Label lblEstado = new Label();

    private FilteredList<JuegoDeMesa> filtrados = new FilteredList<>(datos, j -> true);
    private TextField txtBuscar = new TextField();

    private TextField txtCodigo = new TextField();
    private TextField txtNombre = new TextField();
    private TextField txtEditorial = new TextField();
    private TextField txtDistribuidora = new TextField();
    private TextArea txtDescripcion = new TextArea();
    private TextField txtTarifa = new TextField();
    private TextField txtDias = new TextField();
    private ComboBox<String> cmbTipo = new ComboBox<>(FXCollections.observableArrayList(FAMILIAR, ESTRATEGIA, ROL));

    private TextField txtJugadores = new TextField();
    private TextField txtEdad = new TextField();
    private TextField txtComplejidad = new TextField();
    private CheckBox chkDados = new CheckBox("Requiere dados");
    private TextField txtCantDados = new TextField();
    private TextField txtPersonajes = new TextField();

    private HBox filaJugadores = fila("Cant. jugadores", txtJugadores);
    private HBox filaEdad = fila("Edad minima", txtEdad);
    private HBox filaComplejidad = fila("Complejidad", txtComplejidad);
    private HBox filaDados = fila("", chkDados);
    private HBox filaCantDados = fila("Cant. dados", txtCantDados);
    private HBox filaPersonajes = fila("Cant. personajes", txtPersonajes);

    private JuegoDeMesa juegoSeleccionado;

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
        BorderPane.setMargin(tabla, new Insets(0, 0, 0, 12));

        cargarDatosEnTabla();
        return new Scene(raiz, 1250, 660);
    }

    /////////////////////////////////
    // INICIO Creación de columnas //
    /////////////////////////////////
    
    private void configurarTabla() {
        SortedList<JuegoDeMesa> ordenados = new SortedList<>(filtrados);
        ordenados.comparatorProperty().bind(tabla.comparatorProperty());
        tabla.setItems(ordenados);

        tabla.setPlaceholder(new Label("No hay juegos para mostrar"));

        tabla.getColumns().add(columnaTexto("Codigo", 80, JuegoDeMesa::getCodigo));
        tabla.getColumns().add(columnaTexto("Nombre", 170, JuegoDeMesa::getNombre));
        tabla.getColumns().add(columnaTexto("Tipo", 85, this::obtenerTipoDeJuego));
        tabla.getColumns().add(columnaTexto("Editorial", 120, JuegoDeMesa::getEditorial));
        tabla.getColumns().add(columnaTexto("Distribuidora", 120, JuegoDeMesa::getDistribuidora));
        tabla.getColumns().add(columnaMonto("Tarifa diaria", 95, JuegoDeMesa::getTarifaDiaria));
        tabla.getColumns().add(columnaNumero("Dias", 55, JuegoDeMesa::getDiasPrestamo));
        tabla.getColumns().add(columnaTexto("Detalle", 210, this::detallesDeJuego));
        tabla.getColumns().add(columnaMonto("Costo total", 95, JuegoDeMesa::obtenerCostoTotal));

        tabla.getSelectionModel().selectedItemProperty().addListener((obs, antes, ahora) -> {
            juegoSeleccionado = ahora;
            cmbTipo.setDisable(ahora != null);
            txtCodigo.setDisable(ahora != null);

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
                setText(empty || item == null ? null : "$" + item.longValue());
            }
        });

        return col;
    }

    //////////////////////////////
    // FIN Creación de columnas //
    //////////////////////////////
    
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
        lblForm.setStyle("-fx-font-weight: bold;");

        Button btnGuardar = new Button("Guardar");
        Button btnActualizar = new Button("Actualizar");
        Button btnEliminar = new Button("Eliminar");
        Button btnLimpiar = new Button("Limpiar");

        btnGuardar.setOnAction(e -> guardar());
        btnActualizar.setOnAction(e -> actualizar());
        btnEliminar.setOnAction(e -> eliminar());
        btnLimpiar.setOnAction(e -> limpiarFormulario());
        
        HBox botones = new HBox(8, btnGuardar, btnActualizar, btnEliminar, btnLimpiar);

        lblEstado.setWrapText(true);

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
            botones,
            lblEstado);
        panel.setPadding(new Insets(12));

        ScrollPane scroll = new ScrollPane(panel);
        scroll.setFitToWidth(true);
        scroll.setPrefWidth(380);
        return scroll;
    }

    private void cargarDatosEnTabla() {
        ArrayList<JuegoDeMesa> lista = controller.obtenerTodos();
        if (lista == null) {
            datos.clear();
            lblEstado.setText("No se pudieron leer los juegos en la base de datos");
        } else {
            datos.setAll(lista);
            lblEstado.setText(lista.size() + " juegos cargados");
        }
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

    private void mostrar(HBox box, boolean visible) {
        box.setVisible(visible);
        box.setManaged(visible);
    }

    private void limpiarFormulario() {
        tabla.getSelectionModel().clearSelection();
        juegoSeleccionado = null;
        cmbTipo.setDisable(false);
        txtCodigo.setDisable(false);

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

    private void mostrarEnFormulario(JuegoDeMesa j) {
        cmbTipo.setValue(obtenerTipoDeJuego(j));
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

    //////////////////////////////
    // INICIO Funciones Botones //
    //////////////////////////////
    
    private void guardar() {
        boolean exito = controller.guardarJuego(
            cmbTipo.getValue().toUpperCase(),
            txt(txtCodigo),
            txt(txtNombre),
            txt(txtEditorial),
            txt(txtDistribuidora),
            txt(txtDescripcion),
            txt(txtTarifa),
            txt(txtDias),
            txt(txtComplejidad),
            chkDados.isSelected(),
            txt(txtJugadores),
            txt(txtEdad),
            txt(txtCantDados),
            txt(txtPersonajes)
        );

        if (exito) {
            cargarDatosEnTabla();
            limpiarFormulario();
            lblEstado.setText("Juego guardado correctamente.");
        } else {
            alerta(Alert.AlertType.WARNING, "no se pudo guardar el juego.\n\n" + reglasDe(cmbTipo.getValue().toUpperCase())
                + "\n\n Si los datos estan bien, revise la conexion con la base de datos");
        }
    }

    private void actualizar() {
        if (juegoSeleccionado == null) {
            lblEstado.setText("Seleccione primero un juego de la tabla.");
            return;
        }

        boolean exito = controller.actualizarJuego(
            juegoSeleccionado.getId(),
            cmbTipo.getValue().toUpperCase(),
            txt(txtCodigo),
            txt(txtNombre),
            txt(txtEditorial),
            txt(txtDistribuidora),
            txt(txtDescripcion),
            txt(txtTarifa),
            txt(txtDias),
            txt(txtComplejidad),
            chkDados.isSelected(),
            txt(txtJugadores),
            txt(txtEdad),
            txt(txtCantDados),
            txt(txtPersonajes)
        );

        if (exito) {
            cargarDatosEnTabla();
            limpiarFormulario();
            lblEstado.setText("Juego actualizado correctamente.");
        } else {
            alerta(Alert.AlertType.WARNING, "no se pudo actualizar el juego.\n\n" + reglasDe(cmbTipo.getValue().toUpperCase())
                + "\n\n Si los datos estan bien, revise la conexion con la base de datos");
        }
    }

    private void eliminar() {
        if (juegoSeleccionado == null) {
            alerta(Alert.AlertType.INFORMATION, "Selecciona un juego de la tabla.");
            return;
        }
        Alert confirmar = new Alert(Alert.AlertType.CONFIRMATION,
            "¿Eliminar \"" + juegoSeleccionado.getNombre() + "\"?");
        confirmar.setHeaderText(null);
        confirmar.showAndWait().ifPresent(respuesta -> {
            if (respuesta == ButtonType.OK) {
                if (controller.borrarJuego(juegoSeleccionado.getId())) {
                    cargarDatosEnTabla();
                    limpiarFormulario();
                    lblEstado.setText("Juego eliminado.");
                } else {
                    alerta(Alert.AlertType.ERROR, "No se pudo eliminar el juego.");
                }
            }
        });
    }

    ///////////////////////////
    // FIN Funciones Botones //
    ///////////////////////////

    private void filtrar(String texto) {
        String buscado = texto == null ? "" : texto.trim().toLowerCase();
        filtrados.setPredicate(j -> buscado.isEmpty()
                || j.getNombre().toLowerCase().contains(buscado)
                || j.getCodigo().toLowerCase().contains(buscado)
                || j.getEditorial().toLowerCase().contains(buscado));
    }
    
    private void alerta(Alert.AlertType tipo, String mensaje) {
        Alert alerta = new Alert(tipo, mensaje);
        alerta.setHeaderText(null);
        alerta.showAndWait();
    }





    private HBox fila(String etiqueta, Node control) {
        Label lbl = new Label(etiqueta);
        lbl.setMinWidth(105);
        HBox caja = new HBox(8, lbl, control);
        caja.setAlignment(Pos.CENTER_LEFT);
        HBox.setHgrow(control, Priority.ALWAYS);
        return caja;
    }

    private String txt(TextField campo) {
        return campo.getText() == null ? "" : campo.getText().trim();
    }

    private String txt(TextArea campo) {
        return campo.getText() == null ? "" : campo.getText().trim();
    }

    private String reglasDe(String tipo) {
        String comunes = "Todos los campos son obligatorios.\nTarifa diaria: 0 a 10000.\nDias de prestamo: 3 a 15.";
        switch (tipo) {
            case "FAMILIAR":
                comunes += "\nCant. jugadores: 2 a 10.";
                comunes += "\nEdad minima: 2 a 16";

                return comunes;
            case "ESTRATEGIA":
                comunes += "\nComplejidad: 1 a 10";

                return comunes;
            default:
                comunes += "\nCant. dados: 6 a 12.";
                comunes += "\nCant. personajes: 1 a 5";

                return comunes;
        }
    }

    private String detallesDeJuego(JuegoDeMesa j) {
        if (j instanceof JuegoFamiliar) {
            JuegoFamiliar f = (JuegoFamiliar) j;
            return f.getCantidadJugadores() + " jugadores desde los " + f.getEdadMinimaRecomendada() + " años";
        } else if (j instanceof JuegoEstrategia) {
            JuegoEstrategia e = (JuegoEstrategia) j;
            return "Complejidad " + e.getNivelComplejidad() + "/10" + (e.isRequiereDados() ? " (SÍ usa dados)" : " (NO usa dados)");
        }
        JuegoRol r = (JuegoRol) j;
        return r.getCantidadDados() + " dados, " + r.getCantidadpersonajes() + " personajes";
    }

    private String obtenerTipoDeJuego(JuegoDeMesa j) {
        if (j instanceof JuegoFamiliar) {
            return FAMILIAR;
        } else if (j instanceof JuegoEstrategia) {
            return ESTRATEGIA;
        }
        return ROL;
    }
}
