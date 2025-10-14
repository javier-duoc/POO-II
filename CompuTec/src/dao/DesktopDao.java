/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package dao;

import database.DatabaseConnection;
import Desktop.Desktop1;


import java.sql.*;
import java.util.ArrayList;
import java.util.List;
import model.Desktop;


public class DesktopDao {
    
    public void crear (Desktop1 d) {
         try (CallableStatement cs = DatabaseConnection.get().prepareCall("{CALL sp_desktop_insert(?,?,?,?,?,?,?)}")) {
             cs.setString(1, d.getPotenciaDePoder());
             cs.setString(2, d.getFactorForma());
             cs.setString(3,d.getCPU());
             cs.setString(4, d.getHDD());
             cs.setString(5, d.getRAM());
             cs.setInt (6, d.getPrecio());
             cs.setInt(7, d.getStock());
             cs.execute();
         }catch (SQLException e) {
             throw new RuntimeException ("Error al insertar venta", e);                 
         }
}
    
    public void actualizar (Desktop1 d) {
        try (CallableStatement cs = DatabaseConnection.get().prepareCall("{CALL sp_desktop_insert(?,?,?,?,?,?,?)}")) {
             cs.setString(1, d.getPotenciaDePoder());
             cs.setString(2, d.getFactorForma());
             cs.setString(3,d.getCPU());
             cs.setString(4, d.getHDD());
             cs.setString(5, d.getRAM());
             cs.setInt (6, d.getPrecio());
             cs.setInt(7, d.getStock());
             cs.execute();
         }catch (SQLException e) {
             throw new RuntimeException ("Error al insertar venta", e);                 
    }
  }
    
    public void eliminar (int Rut) {
        try (CallableStatement cs = DatabaseConnection.get().prepareCall("{CALL sp_libro_delete(?)}")) {
            cs.setInt (1, Rut);
            cs.execute();            
        } catch (SQLException e) {
            throw new RuntimeException (e);
        }
    }
    
    public List<Desktop1> listar() {
        List<Desktop1> out = new ArrayList<>();
        try (CallableStatement cs = DatabaseConnection.get().prepareCall("{CALL sp_Desktop1_listar()}")) {
            boolean hasResult = cs.execute();
            if (hasResult) {
                try (ResultSet rs = cs.getResultSet()) {
                    while (rs.next()) {
                        out.add(new Desktop1(
                        rs.getInt("Rut"),
                        rs.getString("Desktop1"), 
                        rs.getDouble("precio")));
                    }
                }
            }
            return out;                                
        }   catch (SQLException e) {
            throw new RuntimeException (e);
        }
    }
    
}









