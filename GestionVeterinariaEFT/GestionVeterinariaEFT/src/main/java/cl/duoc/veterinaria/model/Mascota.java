package cl.duoc.veterinaria.model;
public class Mascota {
 private final long id; private final String nombre,especie,raza; private final int edad; private final Tutor tutor;
 public Mascota(long id,String nombre,String especie,String raza,int edad,Tutor tutor){this.id=id;this.nombre=nombre;this.especie=especie;this.raza=raza;this.edad=edad;this.tutor=tutor;}
 public long getId(){return id;} public String getNombre(){return nombre;} public String getEspecie(){return especie;} public String getRaza(){return raza;} public int getEdad(){return edad;} public Tutor getTutor(){return tutor;}
}
