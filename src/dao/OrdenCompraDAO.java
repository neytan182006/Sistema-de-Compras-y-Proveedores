package dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;

public class OrdenCompraDAO {

    public int crearOrden(int idProveedor) throws SQLException {
        String sql = "INSERT INTO ORDENES_COMPRA (IdProveedor) VALUES (?)";
        try (Connection con = ConexionBD.obtenerConexion();
             PreparedStatement ps = con.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)) {

            ps.setInt(1, idProveedor);
            ps.executeUpdate();
            try (ResultSet generadas = ps.getGeneratedKeys()) {
                generadas.next();
                return generadas.getInt(1);
            }
        }
    }

    public void agregarItem(int idOrden, String descripcion, int cantidad, double precioUnitario) throws SQLException {
        String sql = "INSERT INTO DETALLE_ORDEN (IdOrden, Descripcion, Cantidad, PrecioUnitario) VALUES (?, ?, ?, ?)";
        try (Connection con = ConexionBD.obtenerConexion();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, idOrden);
            ps.setString(2, descripcion);
            ps.setInt(3, cantidad);
            ps.setDouble(4, precioUnitario);
            ps.executeUpdate();
        }
    }

    public boolean marcarRecibida(int idOrden) throws SQLException {
        String sql = "UPDATE ORDENES_COMPRA SET Estado = 'RECIBIDA' WHERE IdOrden = ? AND Estado = 'PENDIENTE'";
        try (Connection con = ConexionBD.obtenerConexion();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, idOrden);
            return ps.executeUpdate() > 0;
        }
    }

    public void mostrarOrden(int idOrden) throws SQLException {
        String sql = "SELECT p.Nombre AS Proveedor, o.Fecha, o.Estado, d.Descripcion, d.Cantidad, d.PrecioUnitario "
                + "FROM ORDENES_COMPRA o "
                + "INNER JOIN PROVEEDORES p ON o.IdProveedor = p.IdProveedor "
                + "LEFT JOIN DETALLE_ORDEN d ON o.IdOrden = d.IdOrden "
                + "WHERE o.IdOrden = ?";

        try (Connection con = ConexionBD.obtenerConexion();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, idOrden);
            try (ResultSet rs = ps.executeQuery()) {
                double total = 0;
                boolean primera = true;
                while (rs.next()) {
                    if (primera) {
                        System.out.printf("Orden #%d - Proveedor: %s - Fecha: %s - Estado: %s%n",
                                idOrden, rs.getString("Proveedor"), rs.getDate("Fecha"), rs.getString("Estado"));
                        primera = false;
                    }
                    if (rs.getString("Descripcion") != null) {
                        double subtotal = rs.getInt("Cantidad") * rs.getDouble("PrecioUnitario");
                        total += subtotal;
                        System.out.printf("  - %-30s x%d @ $%.2f = $%.2f%n",
                                rs.getString("Descripcion"), rs.getInt("Cantidad"),
                                rs.getDouble("PrecioUnitario"), subtotal);
                    }
                }
                System.out.printf("TOTAL: $%.2f%n", total);
            }
        }
    }
}
