package cl.duoc.veterinaria.model;
import java.time.LocalDate;
public abstract class Atencion implements Atendible {
 private final String codigo; private final Mascota mascota; private final LocalDate fecha; private EstadoAtencion estado; private final double extra;
 protected Atencion(String codigo,Mascota mascota,LocalDate fecha,EstadoAtencion estado,double extra){this.codigo=codigo;this.mascota=mascota;this.fecha=fecha;this.estado=estado;this.extra=extra;}
 public abstract double calcularValor(); public abstract String getTipo();
 public String getCodigo(){return codigo;} public Mascota getMascota(){return mascota;} public LocalDate getFecha(){return fecha;} public EstadoAtencion getEstado(){return estado;} public void setEstado(EstadoAtencion estado){this.estado=estado;} public double getExtra(){return extra;}
 @Override public String resumen(){return codigo+" | "+getTipo()+" | "+mascota.getNombre();}
}
