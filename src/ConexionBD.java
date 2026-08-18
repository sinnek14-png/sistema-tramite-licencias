import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;

public class ConexionBD {
    private static final String URL = "jdbc:sqlite:tramites.db";

    static {
        try {
            Class.forName("org.sqlite.JDBC");
        } catch (ClassNotFoundException e) {
            System.err.println("Driver SQLite no encontrado: " + e.getMessage());
        }
    }

    public static Connection conectar() {
        Connection conn = null;
        try {
            conn = DriverManager.getConnection(URL);
            System.out.println("Conexión a SQLite establecida exitosamente.");
        } catch (SQLException e) {
            System.out.println("Error de conexión: " + e.getMessage());
        }
        return conn;
    }

    public static void consultarCiudadanos() {
        String sql = "SELECT id_ciudadano, nombre, apellidos, curp FROM ciudadano";
        
        try (Connection conn = conectar();
             Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery(sql)) {
            
            System.out.println("\n--- CIUDADANOS EN LA BASE DE DATOS ---");
            while (rs.next()) {
                System.out.println("ID: " + rs.getInt("id_ciudadano") + 
                                   " | Nombre: " + rs.getString("nombre") + " " + rs.getString("apellidos") + 
                                   " | CURP: " + rs.getString("curp"));
            }
        } catch (SQLException e) {
            System.out.println("Error al consultar: " + e.getMessage());
        }
    }
}