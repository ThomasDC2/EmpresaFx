package co.edu.uniquindio.App;

import co.edu.uniquindio.Model.CategoriaEmpleado;
import co.edu.uniquindio.Model.Empleado;
import co.edu.uniquindio.Model.EmpleadoPlanta;
import co.edu.uniquindio.Model.Empresa;
import co.edu.uniquindio.ViewController.EmpleadoViewController;
import co.edu.uniquindio.ViewController.EmpresaViewController;
import co.edu.uniquindio.ViewController.MenuViewController;
import co.edu.uniquindio.ViewController.ResumenPagoViewController;
import javafx.application.Application;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.Alert;
import javafx.stage.Stage;

import java.net.URL;

public class    App extends Application {

    private Stage primaryStage;
    public static final Empresa empresa = new Empresa("UQ");

    @Override
    public void start(Stage primaryStage) {
        this.primaryStage = primaryStage;
        this.primaryStage.setTitle("Gestion de Empleados");
        openMenuPrincipal();
    }

    public void openMenuPrincipal() {
        try {
            FXMLLoader loader = crearLoader("menu.fxml");
            Parent rootLayout = loader.load();

            MenuViewController menuViewController = loader.getController();
            menuViewController.setApp(this);

            Scene scene = new Scene(rootLayout);
            primaryStage.setScene(scene);
            primaryStage.show();
        } catch (Exception e) {
            mostrarErrorCarga("No se pudo abrir el menu principal.", e);
        }
    }

    public void openViewPrincipal() {
        try {
            FXMLLoader loader = crearLoader("empresa.fxml");
            Parent rootLayout = loader.load();

            EmpresaViewController empresaViewController = loader.getController();
            empresaViewController.setApp(this);

            Scene scene = new Scene(rootLayout);
            primaryStage.setScene(scene);
            primaryStage.show();
        } catch (Exception e) {
            mostrarErrorCarga("No se pudo abrir la vista de empresa.", e);
        }
    }

    public void openRegistrarEmpleado() {
        openCrudEmpleado("registro");
    }

    public void openEmpleadosRegistrados() {
        openCrudEmpleado("listado");
    }

    public void openResumenPagos() {
        try {
            FXMLLoader loader = crearLoader("resumenPagos.fxml");
            Parent rootLayout = loader.load();

            ResumenPagoViewController resumenPagoViewController = loader.getController();
            resumenPagoViewController.setApp(this);

            Scene scene = new Scene(rootLayout);
            primaryStage.setScene(scene);
            primaryStage.show();
        } catch (Exception e) {
            mostrarErrorCarga("No se pudo abrir el resumen de pagos.", e);
        }
    }

    public void openConsultas() {
        openCrudEmpleado("consultas");
    }

    private void openCrudEmpleado(String seccion) {
        try {
            FXMLLoader loader = crearLoader("crudEmpleado.fxml");
            Parent rootLayout = loader.load();

            EmpleadoViewController empleadoViewController = loader.getController();
            empleadoViewController.setApp(this);
            empleadoViewController.mostrarSeccion(seccion);

            Scene scene = new Scene(rootLayout);
            primaryStage.setScene(scene);
            primaryStage.show();
        } catch (Exception e) {
            mostrarErrorCarga("No se pudo abrir la gestion de empleados.", e);
        }
    }

    private FXMLLoader crearLoader(String nombreFXML) {
        URL recurso = App.class.getResource(nombreFXML);
        if (recurso == null) {
            throw new IllegalStateException("No se encontro el archivo FXML: " + nombreFXML);
        }
        return new FXMLLoader(recurso);
    }

    private void mostrarErrorCarga(String mensaje, Exception exception) {
        exception.printStackTrace();
        Alert alert = new Alert(Alert.AlertType.ERROR);
        alert.setTitle("Error de JavaFX");
        alert.setHeaderText(mensaje);
        alert.setContentText(exception.getClass().getSimpleName() + ": " + exception.getMessage());
        alert.showAndWait();
    }

    public static void main(String[] args) {
        launch();
    }
}
