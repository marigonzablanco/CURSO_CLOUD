package com.hazerta.presentacion;

import com.hazerta.modelo.Customer;
import com.hazerta.modelo.Producto;
import com.hazerta.persistencia.AccesoCustomers;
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

        AccesoCustomers ac = new AccesoCustomers();

        try {
            List <Customer> customers = ac.obtenerCustomer();
            for(Customer c : customers){
                System.out.println(c);
            }

        } catch (SQLException e) {
            throw new RuntimeException(e);
        } catch (ClassNotFoundException e) {
            throw new RuntimeException(e);
        }
        try {
           Customer customer = ac.obtenerCustomer("WOLZA");
            System.out.println(customer.toString());

        } catch (SQLException e) {
            throw new RuntimeException(e);
        } catch (ClassNotFoundException e) {
            throw new RuntimeException(e);
        }

    }
}
