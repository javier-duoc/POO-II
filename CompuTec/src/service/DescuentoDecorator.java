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
public class DescuentoDecorator implements Descuento {
    protected final Descuento PrimeraCompra;
    protected DescuentoDecorator (Descuento PrimeraCompra) {
        this.PrimeraCompra = PrimeraCompra;
    }
    public BigDecimal aplicar (BigDecimal precioBase) {
        return PrimeraCompra.aplicar(precioBase);        
    }
    public String nombre() {
        return PrimeraCompra.nombre();
    }
    
}
