package Asistencia;

import conexion.conexion;
import java.sql.Connection; 
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.logging.Level;
import java.util.logging.Logger;

public class agregarAsistencia {

    public static void main(String[] args) {
        conexion con = new conexion();

        int id_evento = 11;
        int id_usuario = 20;
        boolean confirmo = true;
        boolean asistio = false;

        // SQL para insertar
        String sqlInsert = "INSERT INTO Asistencia (id_evento, id_usuario, confirmo, asistio) VALUES (?, ?, ?, ?)";
        
        // SQL para mostrar asistencia 
        String sqlSelect = "SELECT a.id_asistencia, e.titulo AS nombre_evento, u.nombre AS nombre_usuario, a.confirmo, a.asistio " +
                           "FROM Asistencia a " +
                           "JOIN Evento e ON a.id_evento = e.id_evento " +
                           "JOIN Usuario u ON a.id_usuario = u.id_usuario";

        try (Connection cn = con.getConnection();
             PreparedStatement psInsert = cn.prepareStatement(sqlInsert);
             PreparedStatement psSelect = cn.prepareStatement(sqlSelect)) {

            // Insertar registro
            psInsert.setInt(1, id_evento);
            psInsert.setInt(2, id_usuario);
            psInsert.setBoolean(3, confirmo);
            psInsert.setBoolean(4, asistio);
            psInsert.executeUpdate();
            System.out.println("Registro insertado correctamente");

            // Consultar todos los registros con nombres
            try (ResultSet rs = psSelect.executeQuery()) {
                while (rs.next()) {
                    System.out.println(
                        rs.getInt("id_asistencia") + " : " +
                        rs.getString("nombre_evento") + " - " +
                        rs.getString("nombre_usuario") + " - " +
                        rs.getBoolean("confirmo") + " - " +
                        rs.getBoolean("asistio")
                    );
                }
            }

        } catch (SQLException ex) {
            Logger.getLogger(agregarAsistencia.class.getName()).log(Level.SEVERE, null, ex);
        }
    }
}
