package com.empresaxyz.servicio;

import com.empresaxyz.conexion.ConexionBD;
import com.empresaxyz.dao.ProductoDAO;
import java.sql.Connection;

public class VentaServicio {

    public void registrarVenta(String nombreProducto, int cantidad) {

        Connection conn = null;

        try {
            conn = ConexionBD.conectar();   // 
            conn.setAutoCommit(false);      // 🔴 INICIA TRANSACCIÓN

            ProductoDAO dao = new ProductoDAO(conn);

            // 1️⃣ Descontar inventario
            dao.descontarStock(nombreProducto, cantidad);

            // 2️⃣ Registrar venta (si tienes tabla ventas)
            // dao.registrarVenta(...);

            conn.commit(); // ✅ CONFIRMAR TRANSACCIÓN

            System.out.println("Venta registrada correctamente");

        } catch (Exception e) {
            try {
                if (conn != null) conn.rollback(); // ❌ DESHACER
                System.out.println("Transacción cancelada");
            } catch (Exception ex) {
                ex.printStackTrace();
            }
        }
    }
}