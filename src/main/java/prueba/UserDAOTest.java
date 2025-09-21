// Paquete donde se encuentra la clase
package prueba;

// Importaciones necesarias para trabajar con JDBC
import java.sql.Connection;
import java.sql.DriverManager;

/**
 * Clase de prueba para validar las operaciones de UserDAO.
 * 
 * Su función es comprobar que la aplicación puede:
 * 1. Conectarse a la base de datos MySQL.
 * 2. Registrar un usuario nuevo en la tabla "users".
 * 3. Validar el inicio de sesión con las credenciales proporcionadas.
 */
public class UserDAOTest
{
    public static void main(String[] args) 
    {
        // URL de conexión hacia la base de datos distribuido_quiz
        String url = "jdbc:mysql://localhost:3306/distribuido_quiz";
        
        // Usuario y contraseña configurados en MySQL para este proyecto
        String user = "app_user";
        String password = "Toppy_2013";

        // Se utiliza try-with-resources para que la conexión se cierre automáticamente
        try (Connection conn = DriverManager.getConnection(url, user, password)) 
        {
            // Mensaje que confirma que la conexión fue exitosa
            System.out.println("✅Conexion establecida en UserDAOTest");

            // Se crea un objeto de UserDAO pasando la conexión activa
            UserDAO userDAO = new UserDAO(conn);

            // ---------- Registro de usuario de prueba ----------
            if (userDAO.registerUser("kas", "12345", "Kas Neri")) 
            {
                // Si el método devuelve true, significa que el INSERT fue exitoso
                System.out.println("✅Usuario registrado correctamente");
            } 
            else 
            {
                // Si devuelve false, el registro no se pudo realizar
                System.out.println("No se pudo registrar al usuario");
            }

            // ---------- Validación de inicio de sesión ----------
            if (userDAO.loginUser("kas", "12345")) 
            {
                // El usuario y la contraseña coinciden con un registro de la tabla
                System.out.println("✅Login correcto");
            } 
            else 
            {
                // Si no encuentra coincidencia, se imprime error
                System.out.println("❌Login fallido");
            }

        } 
        catch (Exception e) 
        {
            // En caso de cualquier error, se imprime el stack trace
            e.printStackTrace();
        }
    }
}
