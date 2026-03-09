package com.empresaxyz;

import com.empresaxyz.dao.ProductoDAO;
import com.empresaxyz.modelo.Producto;

import java.util.List;

public class Main {

    public static void main(String[] args) {

        ProductoDAO dao = new ProductoDAO();

        // =========================
        // INSERTAR
        // =========================
        Producto p = new Producto();
        p.setNombre("Monitor LG 24");
        p.setDescripcion("Full HD IPS");
        p.setPrecioVenta(650000);
        p.setStock(15);

        dao.insertar(p);

        // =========================
        // LISTAR
        // =========================
        System.out.println("\n📋 LISTA DE PRODUCTOS:");
        List<Producto> lista = dao.listar();

        for (Producto prod : lista) {
            System.out.println(
                prod.getIdProducto() + " | " +
                prod.getNombre() + " | " +
                prod.getPrecioVenta() + " | Stock: " +
                prod.getStock()
            );
        }

        // =========================
        // ACTUALIZAR STOCK
        // =========================
        dao.actualizarStock(1, 50);
    }
}