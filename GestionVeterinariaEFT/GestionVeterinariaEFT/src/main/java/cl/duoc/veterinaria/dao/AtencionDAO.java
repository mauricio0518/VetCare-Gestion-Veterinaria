package cl.duoc.veterinaria.dao;
import cl.duoc.veterinaria.model.Atencion; import java.sql.SQLException; import java.util.List;
public interface AtencionDAO { List<Atencion> listar() throws SQLException; void insertar(Atencion a) throws SQLException; void actualizar(Atencion a) throws SQLException; void eliminar(String codigo) throws SQLException; }
