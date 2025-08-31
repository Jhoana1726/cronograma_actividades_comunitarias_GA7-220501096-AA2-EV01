package Usuario;

import conexion.conexion;
import java.sql.Connection; 
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.logging.Level;
import java.util.logging.Logger;

public class agregarUsuario {
    public enum Genero {
        F,M,Otro
    }
    public static void main(String[] args) {
        conexion con = new conexion();
        Connection cn;
        Statement st;
        ResultSet rs;

        String nombre = "Jorge Gironza";
        String correo = "jorge2324@gmail.com";
        String celular ="3215678934";
        Genero genero = Genero.M;
        int edad = 38;
        String cedula = "32456789";
        String barrio = "La Arboleda";
        int estrato = 2;
        
        // Insertar datos
        String sql = "INSERT INTO Usuario (nombre, correo, celular, genero, edad, cedula, barrio, estrato ) VALUES ('" + nombre + "','" + correo + "','" + celular + "','" + genero + "','" + edad + "','" + cedula + "','" + barrio + "','" + estrato + "')";
        
        try {
            cn = con.getConnection();
            st = cn.createStatement();
            st.executeUpdate(sql); // Ejecutar INSERT
            System.out.println("Registro insertado correctamente");

            // Consultar todos los registros
            rs = st.executeQuery("SELECT * FROM Usuario");
            while (rs.next()) {
                System.out.println(rs.getInt("id_usuario") + " : " 
                    + rs.getString("nombre") + " - " 
                    + rs.getString("correo") + " - " 
                    + rs.getString("celular") + " - "  
                    + rs.getString("genero") + " - " 
                    + rs.getString("edad") + " - " 
                    + rs.getString("cedula") + " - " 
                    + rs.getString("barrio") + " - " 
                    + rs.getString("estrato"));
            }
            
        } catch (SQLException ex) {
            Logger.getLogger(agregarUsuario.class.getName()).log(Level.SEVERE, null, ex);
        }
    }
}
