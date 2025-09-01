package com.fabianmo.fabian_morales;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.logging.Level;
import java.util.logging.Logger;
import java.sql.ResultSet;

public class Fabian_morales {
    public static void main(String[] args) {
        String url = "jdbc:mysql://localhost:3306/evidencia_fabian";
        String username = "root";
        String password = "";
        
        try {
            Connection conn = DriverManager.getConnection(url, username, password);
            Statement stmt = conn.createStatement();
            
            stmt.execute("""
                         CREATE TABLE IF NOT EXISTS usuarios (id INT AUTO_INCREMENT PRIMARY KEY, nombre VARCHAR(50));""");
            
            stmt.execute("INSERT INTO `usuarios` (`id`, `nombre`) VALUES (NULL, 'fabian');");
            System.out.println("Usuario insertado en la base de datos");
            
            obtenerUsuarios(stmt);
            
            
            stmt.executeUpdate("UPDATE `usuarios` SET `nombre` = 'nestor';");
            System.out.println("Usuario actualizado");
            
            obtenerUsuarios(stmt);
            
            stmt.execute("DELETE FROM `usuarios` WHERE `usuarios`.`nombre` = nestor");
            System.out.println("Usuario eliminados");
      
           obtenerUsuarios(stmt);
            
        } catch (SQLException ex) {
            Logger.getLogger(Fabian_morales.class.getName()).log(Level.SEVERE, null, ex);
        }
        
    }
 private static void obtenerUsuarios(Statement stmt) throws SQLException{
 ResultSet rs = stmt.executeQuery("SELECT * FROM usuarios");
 
 while(rs.next()){
     int id =rs.getInt("id");
     String nombre = rs.getString("nombre");
     System.out.println("Id:"+id+"NOmbre:"+nombre);
 }
 }
}
