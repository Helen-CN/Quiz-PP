// Paquete donde se encuentra la clase
package prueba;

// Importación de las clases necesarias para trabajar con JDBC
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;


// Clase encargada de manejar operaciones sobre la tabla "users"
public class UserDAO 
{
    
    private final Connection conn;

    // Recibe la conexión desde fuera (para mayor flexibilidad)
    public UserDAO(Connection conn) 
    {
        this.conn = conn;
    }

    // Método para registrar un nuevo usuario
    public boolean registerUser(String username, String password, String fullName) 
    {
        String sql = "INSERT INTO users (username, password_hash, full_name) VALUES (?, ?, ?)";
        
        try (PreparedStatement stmt = conn.prepareStatement(sql)) 
        {
            stmt.setString(1, username);
            stmt.setString(2, password); // luego lo cambiamos a hash
            stmt.setString(3, fullName);
            
            int rows = stmt.executeUpdate();
            return rows > 0;
        } catch (SQLException e) 
        {
            System.err.println("❌ Error registrando usuario: " + e.getMessage());
            return false;
        }
    }

    // Método para validar login de usuario
    public boolean loginUser(String username, String password) 
    {
        String sql = "SELECT * FROM users WHERE username = ? AND password_hash = ?";
        
        try (PreparedStatement stmt = conn.prepareStatement(sql)) 
        {
            stmt.setString(1, username);
            stmt.setString(2, password);
            
            ResultSet rs = stmt.executeQuery();
            return rs.next(); // true si encuentra coincidencia
        } catch (SQLException e) 
        {
            System.err.println("❌Error en login: " + e.getMessage());
            return false;
        }
    }
}