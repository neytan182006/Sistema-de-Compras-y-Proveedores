package dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

public class ProveedorDAO {

    public void listar() throws SQLException {
        String sql = "SELECT IdProveedor, Nombre, Contacto, Telefono FROM PROVEEDORES ORDER BY Nombre";
        try (Connection con = ConexionBD.obtenerConexion();
             PreparedStatement ps = con.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {

            while (rs.next()) {
                System.out.printf("[%d] %-25s | Contacto: %-20s | %s%n",
                        rs.getInt("IdProveedor"), rs.getString("Nombre"),
                        rs.getString("Contacto"), rs.getString("Telefono"));
            }
        }
    }
}
