package cl.duoc.veterinaria.config;
import java.sql.*;
public final class Database {
 private static final String USER=System.getenv().getOrDefault("DB_USER","root");
 private static final String PASS=System.getenv().getOrDefault("DB_PASSWORD","mauricio");
 private static final String SERVER="jdbc:mysql://localhost:3305/";
 private static final String URL=SERVER+"vetcare?serverTimezone=UTC&useSSL=false&allowPublicKeyRetrieval=true";
 private Database(){}
 public static Connection get() throws SQLException { return DriverManager.getConnection(URL,USER,PASS); }
 public static void initialize() throws SQLException {
  try(Connection c=DriverManager.getConnection(SERVER+"?serverTimezone=UTC&useSSL=false&allowPublicKeyRetrieval=true",USER,PASS); Statement s=c.createStatement()) { s.executeUpdate("CREATE DATABASE IF NOT EXISTS vetcare CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci"); }
  try(Connection c=get(); Statement s=c.createStatement()) {
   s.executeUpdate("CREATE TABLE IF NOT EXISTS tutor(id BIGINT PRIMARY KEY AUTO_INCREMENT,rut VARCHAR(12) NOT NULL UNIQUE,nombre VARCHAR(100) NOT NULL,telefono VARCHAR(9) NOT NULL)");
   s.executeUpdate("CREATE TABLE IF NOT EXISTS mascota(id BIGINT PRIMARY KEY AUTO_INCREMENT,nombre VARCHAR(70) NOT NULL,especie VARCHAR(20) NOT NULL,raza VARCHAR(50) NOT NULL,edad INT NOT NULL,tutor_id BIGINT NOT NULL,CONSTRAINT uq_mascota_tutor UNIQUE(nombre,tutor_id),CONSTRAINT fk_mascota_tutor FOREIGN KEY(tutor_id) REFERENCES tutor(id))");
   s.executeUpdate("CREATE TABLE IF NOT EXISTS atencion(codigo VARCHAR(9) PRIMARY KEY,tipo VARCHAR(20) NOT NULL,mascota_id BIGINT NOT NULL,fecha DATE NOT NULL,estado VARCHAR(20) NOT NULL,tarifa_extra DECIMAL(10,2) NOT NULL DEFAULT 0,motivo VARCHAR(100),peso DECIMAL(5,2),vacuna VARCHAR(60),dosis DECIMAL(5,2),CONSTRAINT fk_atencion_mascota FOREIGN KEY(mascota_id) REFERENCES mascota(id))");
  }
 }
}
