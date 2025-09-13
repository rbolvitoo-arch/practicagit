/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package proyectofinal;

import java.sql.SQLException;

/**
 *
 * @author rosel
 */
public class MainPrincipal {
    public static void main(String[] args) throws SQLException {
        // TODO code application logic here
        
        CreateConexion conexion = new CreateConexion ();
        conexion.getConection();
    }
    
}
