/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package dao;


import database.DatabaseConnection;
import java.util.ArrayList;
import java.util.List;
import model.Cliente;
import java.sql.*;


/**
 *
 * @author javie
 */
public class ClienteDao {
    
    public void crear (Cliente c) {
        try (CallableStatement cs = DatabaseConnection.get().prepareCall("{Call sp_cliente_insert(?,?,?,?,?,?)}")) {
            cs.setInt(1, c.getRut());
            cs.setString(2, c.getNombreCompleto());
            cs.setString(3, c.getCorreo());
            cs.setInt(4, c.getTelefono());
            cs.setString(5, c.getDireccion());
            cs.setString(6, c.getComuna());
            cs.execute();
        }   catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }
  



    
    
    public void actualizar (Cliente c) {
       try (CallableStatement cs = DatabaseConnection.get().prepareCall("{Call sp_cliente_update(?,?,?,?,?,?)}")) {
           cs.setInt(1, c.getRut());
            cs.setString(2, c.getNombreCompleto());
            cs.setString(3, c.getCorreo());
            cs.setInt(4, c.getTelefono());
            cs.setString(5, c.getDireccion());
            cs.setString(6, c.getComuna());
            cs.execute();
        }   catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }
    
    public void eliminar (int rut) {
        try (CallableStatement cs = DatabaseConnection.get().prepareCall("{Call sp_cliente_delete(?)}")) {
            cs.setInt(1, rut);
            cs.execute();
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
        
    }
    
    public List<Cliente> listar() {
        List<Cliente> out = new ArrayList<>();
         try (CallableStatement cs = DatabaseConnection.get().prepareCall("{CALL sp_cliente_listar()}")) { 
             boolean hasResult = cs.execute();
             if (hasResult) {
               try (ResultSet rs = cs.getResultSet()) {                    
                 while (rs.next()) {
                     out.add(new Cliente (
                     rs.getInt("rut"),
                     rs.getString("nombreCompleto"),
                     rs.getString("correo")));
                 }
             }
         }
         return out;         
    } catch (SQLException e) {
        throw new RuntimeException(e);
    }
        
    }
    
}