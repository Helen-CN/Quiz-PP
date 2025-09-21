// Paquete donde se encuentra la clase
package prueba;

// Importación de las clases necesarias para trabajar con JDBC
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

/**
 * Clase de prueba para verificar la conexión con la base de datos MySQL.
 */
public class DBConnectionTest 
{
    public static void main(String[] args) 
    {
        // URL de conexión hacia la base de datos distribuido_quiz
        // Formato: jdbc:mysql://host:puerto/nombre_base
        String url = "jdbc:mysql://localhost:3306/distribuido_quiz";

        // Usuario creado específicamente para este proyecto
        String user = "app_user";   

        // Contraseña definida para app_user
        String password = "Toppy_2013"; 

        try (
            // Se establece la conexión utilizando DriverManager
            Connection conn = DriverManager.getConnection(url, user, password)
        ) 
        {
            // Si la conexión es exitosa, se imprime un mensaje en consola
            System.out.println("✅ Conexión exitosa a MySQL!");
        } 
        catch (SQLException e) 
        {
            // En caso de error, se captura la excepción y se imprime el mensaje
            System.err.println("❌ Error al conectar: " + e.getMessage());
        }
    }
}
