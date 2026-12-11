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
import javafx.geometry.Insets;
import javafx.scene.Scene;
import javafx.scene.control.Label;
import javafx.scene.control.TableCell;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.layout.BorderPane;
import javafx.scene.layout.VBox;

public class JuegoView {
    public Scene crearEscena() {
        Label titulo = new Label("Los Sureños - Prestamos de juegos");
        titulo.setStyle("-fx-font-size: 20px; -fx-font-weight: bold;");
        VBox arriba = new VBox(8, titulo);
        arriba.setPadding(new Insets(12));

        BorderPane raiz = new BorderPane();
        raiz.setTop(arriba);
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
        tabla.setItems(datos);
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

}
