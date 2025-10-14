/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package service;

import dao.VentaDao;
import java.math.BigDecimal;


/**
 *
 * @author javie
 */
public class VentaService {
    private final VentaDao ventaDao = new VentaDao();
    
    public void registrarVenta(int rut, int DesktopID, BigDecimal precioBase, Descuento estrategia) {
        BigDecimal precioFinal = estrategia.aplicar(precioBase);
        String etiqueta = estrategia.nombre();
        ventaDao.insertar (rut, DesktopID, precioBase, precioFinal, etiqueta);
        
    }
    
}
