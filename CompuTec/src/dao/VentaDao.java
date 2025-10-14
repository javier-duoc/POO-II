/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package dao;

import database.DatabaseConnection;
import java.math.BigDecimal;
import java.sql.SQLException;
import model.Desktop;

/**
 *
 * @author javie
 */
public class VentaDao {
    
    public void insertar (int Rut, Desktop, BigDecimal precioBase, BigDecimal precioFinal, String descuentoAplicado) {
        final String sql = "{CALL sp_venta_insert(?,?,?,?,?)}";
        try (CallableStatement cs = DatabaseConnection.get().prepareCall(sql)) {
      cs.setInt(1, Rut);
      cs.setInt(2,Desktop1);
      cs.setBigDecimal(3, precioBase);
      cs.setBigDecimal(4, precioFinal);
      cs.setString(5, descuentoAplicado);
      cs.execute();
    } catch (SQLException e) {
      throw new RuntimeException("Error al insertar venta", e);
    }
  }
            
        }
        
    
    
    

