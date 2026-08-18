import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.Statement;
import java.sql.SQLException;

public class InicializarBD {
    private static final String URL = "jdbc:sqlite:tramites.db";

    public static void main(String[] args) {
        try {
            Class.forName("org.sqlite.JDBC");
            Connection conn = DriverManager.getConnection(URL);
            Statement stmt = conn.createStatement();

            // Crear tabla ciudadano
            stmt.execute(
                "CREATE TABLE IF NOT EXISTS ciudadano (" +
                "id_ciudadano INTEGER PRIMARY KEY," +
                "nombre TEXT NOT NULL," +
                "apellidos TEXT NOT NULL," +
                "curp TEXT UNIQUE NOT NULL," +
                "email TEXT," +
                "domicilio TEXT," +
                "telefono TEXT" +
                ");"
            );

            // Insertar datos de ejemplo
            stmt.execute(
                "INSERT OR IGNORE INTO ciudadano VALUES (" +
                "1, 'Ana', 'López', 'LOPA950101MDFXXX', 'ana@email.com', 'Av. Insurgentes 123', '5551234567')" +
                ";"
            );

            System.out.println("Base de datos inicializada correctamente.");
            stmt.close();
            conn.close();
        } catch (ClassNotFoundException | SQLException e) {
            e.printStackTrace();
        }
    }
}