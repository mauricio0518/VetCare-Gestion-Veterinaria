package cl.duoc.veterinaria;
import cl.duoc.veterinaria.config.Database;
import javafx.application.Application;
import javafx.fxml.FXMLLoader;
import javafx.scene.Scene;
import javafx.scene.control.Alert;
import javafx.stage.Stage;
public class MainApp extends Application {
 @Override public void start(Stage stage) throws Exception {
  try { Database.initialize(); }
  catch (Exception ex) { Alert a=new Alert(Alert.AlertType.ERROR); a.setTitle("Conexión MySQL"); a.setHeaderText("No fue posible conectar con MySQL"); a.setContentText("Verifica que MySQL Server esté iniciado y que el usuario/clave estén configurados en Database.java.\\nDetalle: "+ex.getMessage()); a.showAndWait(); throw ex; }
  FXMLLoader loader=new FXMLLoader(getClass().getResource("/fxml/main.fxml"));
  Scene scene=new Scene(loader.load(),1120,700); scene.getStylesheets().add(getClass().getResource("/css/style.css").toExternalForm());
  stage.setTitle("VetCare | Gestión veterinaria"); stage.setMinWidth(1000); stage.setMinHeight(650); stage.setScene(scene); stage.show();
 }
 public static void main(String[] args){launch(args);}
}
