package cl.duoc.veterinaria.controller;
import cl.duoc.veterinaria.model.*; import cl.duoc.veterinaria.repository.AtencionRepository;
import javafx.fxml.FXML; import javafx.scene.control.*; import java.time.LocalDate;
public class FormController {
 @FXML private TextField codigo,nombre,raza,edad,rut,dueno,telefono,motivo,peso,vacuna,dosis,extra;
 @FXML private ComboBox<String> tipo,especie; @FXML private DatePicker fecha; @FXML private Label consultaLabel,vacunaLabel;
 private AtencionRepository repo; private Atencion original; private Runnable refresh;
 public void configurar(AtencionRepository r,Atencion a,Runnable cb){repo=r;original=a;refresh=cb;tipo.getItems().setAll("CONSULTA","VACUNACION");especie.getItems().setAll("Perro","Gato","Ave","Conejo","Otro");fecha.setValue(LocalDate.now());extra.setText("0");tipo.valueProperty().addListener((o,x,y)->campos());
  if(a==null){codigo.setText("VET-");tipo.setValue("CONSULTA");}else{codigo.setText(a.getCodigo());codigo.setDisable(true);Mascota m=a.getMascota();Tutor t=m.getTutor();nombre.setText(m.getNombre());especie.setValue(m.getEspecie());raza.setText(m.getRaza());edad.setText(String.valueOf(m.getEdad()));rut.setText(t.getRut());dueno.setText(t.getNombre());telefono.setText(t.getTelefono());fecha.setValue(a.getFecha());extra.setText(String.valueOf(a.getExtra()));tipo.setValue(a.getTipo());if(a instanceof ConsultaGeneral c){motivo.setText(c.getMotivo());peso.setText(String.valueOf(c.getPeso()));}if(a instanceof Vacunacion v){vacuna.setText(v.getVacuna());dosis.setText(String.valueOf(v.getDosis()));}}
  campos();
 }
 private void campos(){boolean consulta="CONSULTA".equals(tipo.getValue());motivo.setDisable(!consulta);peso.setDisable(!consulta);vacuna.setDisable(consulta);dosis.setDisable(consulta);consultaLabel.setDisable(!consulta);vacunaLabel.setDisable(consulta);}
 @FXML private void guardar(){try{Tutor t=new Tutor(0,rut.getText().trim(),dueno.getText().trim(),telefono.getText().trim());Mascota m=new Mascota(0,nombre.getText().trim(),especie.getValue(),raza.getText().trim(),Integer.parseInt(edad.getText().trim()),t);double ex=Double.parseDouble(extra.getText().trim().replace(',','.'));Atencion a;
  if("CONSULTA".equals(tipo.getValue()))a=new ConsultaGeneral(codigo.getText().trim().toUpperCase(),m,fecha.getValue(),original==null?EstadoAtencion.AGENDADA:original.getEstado(),ex,motivo.getText().trim(),Double.parseDouble(peso.getText().trim().replace(',','.')));
  else a=new Vacunacion(codigo.getText().trim().toUpperCase(),m,fecha.getValue(),original==null?EstadoAtencion.AGENDADA:original.getEstado(),ex,vacuna.getText().trim(),Double.parseDouble(dosis.getText().trim().replace(',','.')));
  if(original==null)repo.registrar(a);else repo.actualizar(a);refresh.run();((javafx.stage.Stage)codigo.getScene().getWindow()).close();
 }catch(NumberFormatException e){error("Revisa los números","Edad, peso, dosis y tarifa adicional deben ser números válidos.");}catch(Exception e){error("No se pudo guardar",e.getMessage());}}
 private void error(String h,String m){Alert a=new Alert(Alert.AlertType.ERROR);a.setTitle("Validación VetCare");a.setHeaderText(h);a.setContentText(m);a.showAndWait();}
 @FXML private void cancelar(){((javafx.stage.Stage)codigo.getScene().getWindow()).close();}
}
