package com.hazerta.persistencia;

import com.hazerta.modelo.Customer;
import com.hazerta.modelo.Producto;

import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.ArrayList;
import java.util.List;

public class AccesoCustomers extends Conexion{
    public List<Customer> obtenerCustomer() throws SQLException, ClassNotFoundException {
        //1.declarar variables conexion, statement y resulset
        Statement sentencia;
        ResultSet rejilla;
        List <Customer> listCustoner = new ArrayList<>();
        String sql= "SELECT customer_id, company_name FROM customers";

        //2.abrir contexion
        abriConexion();
        // 3.crear sentencia
        sentencia = miConexion.createStatement();
        //4.ejecutar sentencia
        rejilla = sentencia.executeQuery(sql);
        // 5. procesar resultados
        while(rejilla.next()){
            Customer p = new Customer();
            p.setId(rejilla.getString("customer_id"));
            p.setNombre(rejilla.getString("company_name"));
            listCustoner.add(p);
        }

        //6. cerrar conexion
        cerrarConexion();
        //7. devolver resultado
        return listCustoner;
    }

    public Customer obtenerCustomer(String id) throws SQLException, ClassNotFoundException {
        //1.declarar variables conexion, statement y resulset
        Statement sentencia;
        ResultSet rejilla;
        List <Customer> listCustoner = new ArrayList<>();
        String sql= "SELECT * FROM customers WHERE customer_id ='"+id+"'";
                ;

        abriConexion();
        // 3.crear sentencia
        sentencia = miConexion.createStatement();
        //4.ejecutar sentencia
        rejilla = sentencia.executeQuery(sql);
        // 5. procesar resultados
        while(rejilla.next()){
            Customer p = new Customer();
            p.setId(rejilla.getString("customer_id"));
            p.setNombre(rejilla.getString("company_name"));
            listCustoner.add(p);
        }

        return listCustoner.get(0);
    }
}
