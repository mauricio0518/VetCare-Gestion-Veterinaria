package cl.duoc.veterinaria.model;
import java.time.LocalDate;
public class Vacunacion extends Atencion {
 private final String vacuna; private final double dosis;
 public Vacunacion(String c,Mascota m,LocalDate f,EstadoAtencion e,double x,String vacuna,double dosis){super(c,m,f,e,x);this.vacuna=vacuna;this.dosis=dosis;}
 public String getVacuna(){return vacuna;} public double getDosis(){return dosis;} public String getTipo(){return "VACUNACION";}
 @Override public double calcularValor(){return 18000+(dosis*2500)+getExtra();}
 @Override public String resumen(){return super.resumen()+" | Vacuna: "+vacuna;}
}
