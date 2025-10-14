/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package service;

import java.math.BigDecimal;

/**
 *
 * @author javie
 */
public interface Descuento {
    BigDecimal aplicar (BigDecimal precioBase);
    String nombre();
    
}
