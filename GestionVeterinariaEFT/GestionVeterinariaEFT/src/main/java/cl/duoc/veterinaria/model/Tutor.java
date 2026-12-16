package cl.duoc.veterinaria.model;
public class Tutor {
 private final long id; private final String rut,nombre,telefono;
 public Tutor(long id,String rut,String nombre,String telefono){this.id=id;this.rut=rut;this.nombre=nombre;this.telefono=telefono;}
 public long getId(){return id;} public String getRut(){return rut;} public String getNombre(){return nombre;} public String getTelefono(){return telefono;}
}
