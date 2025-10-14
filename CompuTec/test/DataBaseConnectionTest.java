
import database.DatabaseConnection;
import org.junit.Test;

/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

/**
 *
 * @author javie
 */
public class DataBaseConnectionTest {
    
    @Test
    public void get_devuelveSiempreLaMismaConexion() {
        Connection c1 = DatabaseConnection.get();
        Connection c2 = DatabaseConnection.get();
        
        assertSame("Debe ser la misma conexion (Singleton por instancia unica", c1, c2);
    }
        
        
        @Test
        public void conexion_noEsNula_y_noEstaCerrada() throws SQLException {
        Connection cn = DatabaseConnection.get();
        
        assertNotNull(cn);
        
        assertFalse ("La conexion no deberia estar cerrada" , cn.isClosed());
    }
        
        @Test 
        public void verificarConexionBD() throws SQLException {
        try (Statement st = DatabaseConnection.get().createStatement();
                ResultSet rs = st.executeQuery("SELECT 1")) {
            
            assertTrue ("SELECT 1 debe volver una fila", rs.next());
            
            assertEquals(1, rs.getInt(1));
        }
                
    }
        
    }
    

