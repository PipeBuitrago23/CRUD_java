import java.sql.*;
import java.util.ArrayList;

public class ProveedorDAO {

    public boolean insertar(Proveedor p) {
        String sql = "INSERT INTO proveedor (nit, nombre, telefono, direccion) VALUES (?, ?, ?, ?)";

        try (Connection con = Conexion.conectar();
                PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setString(1, p.getNit());
            ps.setString(2, p.getNombre());
            ps.setString(3, p.getTelefono());
            ps.setString(4, p.getDireccion());

            ps.executeUpdate();
            return true;

        } catch (Exception e) {
            System.out.println("Error insertando: " + e.getMessage());
            return false;
        }
    }

    public boolean actualizar(Proveedor p) {
        String sql = "UPDATE proveedor SET nombre=?, telefono=?, direccion=? WHERE nit=?";

        try (Connection con = Conexion.conectar();
                PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setString(1, p.getNombre());
            ps.setString(2, p.getTelefono());
            ps.setString(3, p.getDireccion());
            ps.setString(4, p.getNit());

            ps.executeUpdate();
            return true;

        } catch (Exception e) {
            System.out.println("Error actualizando: " + e.getMessage());
            return false;
        }
    }

    public boolean eliminar(String nit) {
        String sql = "DELETE FROM proveedor WHERE nit=?";

        try (Connection con = Conexion.conectar();
                PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setString(1, nit);
            ps.executeUpdate();
            return true;

        } catch (Exception e) {
            System.out.println("Error eliminando: " + e.getMessage());
            return false;
        }
    }

    public ArrayList<Proveedor> listar() {
        ArrayList<Proveedor> lista = new ArrayList<>();
        String sql = "SELECT * FROM proveedor";

        try (Connection con = Conexion.conectar();
                Statement st = con.createStatement();
                ResultSet rs = st.executeQuery(sql)) {

            while (rs.next()) {
                lista.add(new Proveedor(
                        rs.getString("nit"),
                        rs.getString("nombre"),
                        rs.getString("telefono"),
                        rs.getString("direccion")));
            }
        } catch (Exception e) {
            System.out.println("Error consultando: " + e.getMessage());
        }
        return lista;
    }
}
