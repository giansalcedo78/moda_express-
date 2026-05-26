/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package modaexpress_gm;

import java.sql.*;
import java.util.logging.Level;
import java.util.logging.Logger;

public class Conexion {
    //atributos
    String h, user, cl, bd, sql;
    Connection con;
    Statement st;
    ResultSet rs;
     // Método constructor
    public Conexion (){
        try { 
            h= "localhost";
            user= "root";
            cl= "";
            bd="moda_GM";
            Class.forName("com.mysql.cj.jdbc.Driver");
            con = DriverManager.getConnection("jdbc:mysql://localhost/"+bd,user,cl);
            st = con.createStatement();
   }
        catch (Exception ex) {
            Logger.getLogger(Conexion.class.getName()).log(Level.SEVERE,null,ex);
            
        }
        
    }
    
    //Método para crear datos
    public void CrearDatos(String tb, String cmp, String dt) throws SQLException{
        sql = "INSERT INTO "+ tb +"("+ cmp +")  VALUES ("+ dt +")";
        System.out.println(sql);
        int x = st.executeUpdate(sql);
        System.out.println("Datos creados");
        
        
    }
    
   //Método para modificar datos  
        public void modDatos(String tb, String cmp, String dt) throws SQLException{
        sql = "UPDATE "+ tb +" SET "+ dt +"  WHERE " + cmp;
        System.out.println(sql);
        int x = st.executeUpdate(sql);
        System.out.println("Datos modificados");
        
        
    }
    //Método de consulta generico
    public ResultSet consDatos(String tabla) throws SQLException{
     sql = "SELECT * FROM " + tabla;   
     rs = st.executeQuery(sql);
     return  rs;
    }
    
    //metodo de eliminar
    public void eliDatos(String tabla, String campos) throws SQLException{
     sql = "DELETE FROM " + tabla + " WHERE " + campos;   
     int x = st.executeUpdate(sql);
     System.out.println("Datos eliminados");
     
    }
    
}
