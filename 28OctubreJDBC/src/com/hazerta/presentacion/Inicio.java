package com.hazerta.presentacion;

import com.hazerta.modelo.Producto;
import com.hazerta.persistencia.AccesoProductos;

import java.sql.SQLException;
import java.util.List;

public class Inicio {
    public static void main(String[] args) {
        System.out.println("Aplicacion iniciada");

        AccesoProductos ap = new AccesoProductos();

        try {
         List<Producto> productos = ap.obtenerProductos();

         for(Producto p : productos){
             System.out.println(p.toString());
         }

        } catch (ClassNotFoundException e) {
            System.out.println(e.toString());
        } catch (SQLException e) {
            System.out.println(e.toString());
        }

    }
}
