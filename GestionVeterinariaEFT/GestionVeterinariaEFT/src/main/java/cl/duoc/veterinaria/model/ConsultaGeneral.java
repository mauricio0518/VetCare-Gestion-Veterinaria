package cl.duoc.veterinaria.model;
import java.time.LocalDate;
public class ConsultaGeneral extends Atencion {
 private final String motivo; private final double peso;
 public ConsultaGeneral(String c,Mascota m,LocalDate f,EstadoAtencion e,double x,String motivo,double peso){super(c,m,f,e,x);this.motivo=motivo;this.peso=peso;}
 public String getMotivo(){return motivo;} public double getPeso(){return peso;} public String getTipo(){return "CONSULTA";}
 @Override public double calcularValor(){return 25000+getExtra();}
 @Override public String resumen(){return super.resumen()+" | Motivo: "+motivo;}
}
