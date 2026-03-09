package com.empresaxyz.dao;

import com.empresaxyz.conexion.ConexionBD;
import com.empresaxyz.modelo.Producto;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class ProductoDAO {

    // 🔴 Conexión para transacciones
    private Connection conn;

    // =====================================
    // CONSTRUCTOR NORMAL (sin transacción)
    // =====================================
    public ProductoDAO() {}

    // =====================================
    // CONSTRUCTOR CON TRANSACCIÓN
    // =====================================
    public ProductoDAO(Connection conn) {
        this.conn = conn;
    }

    // =====================================
    // INSERTAR PRODUCTO
    // =====================================
    public void insertar(Producto p) {

        String sql = "INSERT INTO productos(nombre, descripcion, precio_venta, stock) VALUES (?, ?, ?, ?)";

        try (Connection cn = ConexionBD.conectar();
             PreparedStatement ps = cn.prepareStatement(sql)) {

            ps.setString(1, p.getNombre());
            ps.setString(2, p.getDescripcion());
            ps.setDouble(3, p.getPrecioVenta());
            ps.setInt(4, p.getStock());

            ps.executeUpdate();
            System.out.println("✔ Producto insertado correctamente");

        } catch (SQLException e) {
            System.out.println("❌ Error al insertar: " + e.getMessage());
        }
    }

    // =====================================
    // LISTAR PRODUCTOS
    // =====================================
    public List<Producto> listar() {

        List<Producto> lista = new ArrayList<>();
        String sql = "SELECT * FROM productos";

        try (Connection cn = ConexionBD.conectar();
             Statement st = cn.createStatement();
             ResultSet rs = st.executeQuery(sql)) {

            while (rs.next()) {
                Producto p = new Producto();

                p.setIdProducto(rs.getInt("id_producto"));
                p.setNombre(rs.getString("nombre"));
                p.setDescripcion(rs.getString("descripcion"));
                p.setPrecioVenta(rs.getDouble("precio_venta"));
                p.setStock(rs.getInt("stock"));

                lista.add(p);
            }

            System.out.println("📋 Productos listados: " + lista.size());

        } catch (SQLException e) {
            System.out.println("❌ Error al listar: " + e.getMessage());
        }

        return lista;
    }

    // =====================================
    // ACTUALIZAR STOCK POR ID
    // =====================================
    public void actualizarStock(int idProducto, int nuevoStock) {

        String sql = "UPDATE productos SET stock = ? WHERE id_producto = ?";

        try (Connection cn = ConexionBD.conectar();
             PreparedStatement ps = cn.prepareStatement(sql)) {

            ps.setInt(1, nuevoStock);
            ps.setInt(2, idProducto);

            int filas = ps.executeUpdate();

            if (filas > 0) {
                System.out.println("🔄 Stock actualizado correctamente");
            }

        } catch (SQLException e) {
            System.out.println("❌ Error al actualizar stock: " + e.getMessage());
        }
    }

    // =====================================
    // DESCONTAR STOCK POR NOMBRE (NORMAL)
    // =====================================
    public void actualizarStockPorNombre(String nombre, int cantidadVendida) {

        String sql = "UPDATE productos SET stock = stock - ? WHERE nombre = ?";

        try (Connection cn = ConexionBD.conectar();
             PreparedStatement ps = cn.prepareStatement(sql)) {

            ps.setInt(1, cantidadVendida);
            ps.setString(2, nombre);

            int filas = ps.executeUpdate();

            if (filas > 0) {
                System.out.println("🛒 Venta aplicada. Stock descontado");
            } else {
                System.out.println("⚠ Producto no encontrado");
            }

        } catch (SQLException e) {
            System.out.println("❌ Error al descontar stock: " + e.getMessage());
        }
    }

    // =====================================
    // 🔴 DESCONTAR STOCK (TRANSACCIONAL)
    // =====================================
    public void descontarStock(String nombre, int cantidadVendida) throws Exception {

        String sql = "UPDATE productos SET stock = stock - ? WHERE nombre = ?";

        PreparedStatement ps = conn.prepareStatement(sql);
        ps.setInt(1, cantidadVendida);
        ps.setString(2, nombre);

        int filas = ps.executeUpdate();

        if (filas == 0) {
            throw new Exception("Producto no encontrado");
        }

        System.out.println("🧾 Stock descontado dentro de transacción");
    }
}