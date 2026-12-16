package cl.duoc.veterinaria.dao;
import cl.duoc.veterinaria.config.Database; import cl.duoc.veterinaria.model.*;
import java.sql.*; import java.util.ArrayList; import java.util.List;
public class MySqlAtencionDAO implements AtencionDAO {
 private static final String SELECT="SELECT a.codigo,a.tipo,a.fecha,a.estado,a.tarifa_extra,a.motivo,a.peso,a.vacuna,a.dosis,m.id mascota_id,m.nombre mascota_nombre,m.especie,m.raza,m.edad,t.id tutor_id,t.rut,t.nombre tutor_nombre,t.telefono FROM atencion a JOIN mascota m ON a.mascota_id=m.id JOIN tutor t ON m.tutor_id=t.id ";
 @Override public List<Atencion> listar() throws SQLException {
  List<Atencion> lista=new ArrayList<>(); try(Connection c=Database.get();PreparedStatement p=c.prepareStatement(SELECT+"ORDER BY a.fecha DESC,a.codigo");ResultSet r=p.executeQuery()){
   while(r.next()) { Tutor t=new Tutor(r.getLong("tutor_id"),r.getString("rut"),r.getString("tutor_nombre"),r.getString("telefono")); Mascota m=new Mascota(r.getLong("mascota_id"),r.getString("mascota_nombre"),r.getString("especie"),r.getString("raza"),r.getInt("edad"),t); EstadoAtencion e=EstadoAtencion.valueOf(r.getString("estado")); String tipo=r.getString("tipo");
    if("CONSULTA".equals(tipo)) lista.add(new ConsultaGeneral(r.getString("codigo"),m,r.getDate("fecha").toLocalDate(),e,r.getDouble("tarifa_extra"),r.getString("motivo"),r.getDouble("peso")));
    else lista.add(new Vacunacion(r.getString("codigo"),m,r.getDate("fecha").toLocalDate(),e,r.getDouble("tarifa_extra"),r.getString("vacuna"),r.getDouble("dosis")));
   }
  } return lista;
 }
 private long tutor(Connection c,Tutor t) throws SQLException {
  try(PreparedStatement p=c.prepareStatement("SELECT id FROM tutor WHERE rut=?")){p.setString(1,t.getRut());try(ResultSet r=p.executeQuery()){if(r.next()){long id=r.getLong(1);try(PreparedStatement u=c.prepareStatement("UPDATE tutor SET nombre=?,telefono=? WHERE id=?")){u.setString(1,t.getNombre());u.setString(2,t.getTelefono());u.setLong(3,id);u.executeUpdate();}return id;}}}
  try(PreparedStatement p=c.prepareStatement("INSERT INTO tutor(rut,nombre,telefono) VALUES(?,?,?)",Statement.RETURN_GENERATED_KEYS)){p.setString(1,t.getRut());p.setString(2,t.getNombre());p.setString(3,t.getTelefono());p.executeUpdate();try(ResultSet k=p.getGeneratedKeys()){k.next();return k.getLong(1);}}
 }
 private long mascota(Connection c,Mascota m,long tutorId) throws SQLException {
  try(PreparedStatement p=c.prepareStatement("SELECT id FROM mascota WHERE nombre=? AND tutor_id=?")){p.setString(1,m.getNombre());p.setLong(2,tutorId);try(ResultSet r=p.executeQuery()){if(r.next()){long id=r.getLong(1);try(PreparedStatement u=c.prepareStatement("UPDATE mascota SET especie=?,raza=?,edad=? WHERE id=?")){u.setString(1,m.getEspecie());u.setString(2,m.getRaza());u.setInt(3,m.getEdad());u.setLong(4,id);u.executeUpdate();}return id;}}}
  try(PreparedStatement p=c.prepareStatement("INSERT INTO mascota(nombre,especie,raza,edad,tutor_id) VALUES(?,?,?,?,?)",Statement.RETURN_GENERATED_KEYS)){p.setString(1,m.getNombre());p.setString(2,m.getEspecie());p.setString(3,m.getRaza());p.setInt(4,m.getEdad());p.setLong(5,tutorId);p.executeUpdate();try(ResultSet k=p.getGeneratedKeys()){k.next();return k.getLong(1);}}
 }
 private void guardar(Atencion a,boolean actualizar) throws SQLException {
  try(Connection c=Database.get()){c.setAutoCommit(false);try{long tid=tutor(c,a.getMascota().getTutor());long mid=mascota(c,a.getMascota(),tid);
   String sql=actualizar?"UPDATE atencion SET tipo=?,mascota_id=?,fecha=?,estado=?,tarifa_extra=?,motivo=?,peso=?,vacuna=?,dosis=? WHERE codigo=?":"INSERT INTO atencion(tipo,mascota_id,fecha,estado,tarifa_extra,motivo,peso,vacuna,dosis,codigo) VALUES(?,?,?,?,?,?,?,?,?,?)";
   try(PreparedStatement p=c.prepareStatement(sql)){p.setString(1,a.getTipo());p.setLong(2,mid);p.setDate(3,Date.valueOf(a.getFecha()));p.setString(4,a.getEstado().name());p.setDouble(5,a.getExtra());p.setString(6,a instanceof ConsultaGeneral x?x.getMotivo():null);p.setObject(7,a instanceof ConsultaGeneral x?x.getPeso():null);p.setString(8,a instanceof Vacunacion x?x.getVacuna():null);p.setObject(9,a instanceof Vacunacion x?x.getDosis():null);p.setString(10,a.getCodigo());p.executeUpdate();}
   c.commit();}catch(Exception ex){c.rollback();if(ex instanceof SQLException se)throw se;throw new SQLException(ex);}}
 }
 @Override public void insertar(Atencion a)throws SQLException{guardar(a,false);} @Override public void actualizar(Atencion a)throws SQLException{guardar(a,true);}
 @Override public void eliminar(String codigo)throws SQLException{try(Connection c=Database.get();PreparedStatement p=c.prepareStatement("DELETE FROM atencion WHERE codigo=?")){p.setString(1,codigo);p.executeUpdate();}}
}
