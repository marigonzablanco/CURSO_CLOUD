package com.hazerta.persistencia;

import com.hazerta.modelo.Producto;

import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.ArrayList;
import java.util.List;

public class AccesoProductos extends Conexion{

    public List<Producto> obtenerProductos() throws SQLException, ClassNotFoundException {
        //1.declarar variables conexion, statement y resulset
        Statement sentencia;
        ResultSet rejilla;
        List <Producto> listProducto = new ArrayList<>();
        String sql= "SELECT product_id, product_name FROM products";

        //2.abrir contexion
        abriConexion();
        // 3.crear sentencia
        sentencia = miConexion.createStatement();
        //4.ejecutar sentencia
        rejilla = sentencia.executeQuery(sql);
        // 5. procesar resultados
        while(rejilla.next()){
            Producto p = new Producto();
            p.setId(rejilla.getInt("product_id"));
            p.setNombre(rejilla.getString("product_name"));
            listProducto.add(p);
        }

        //6. cerrar conexion
        cerrarConexion();
        //7. devolver resultado
        return listProducto;
    }
}
