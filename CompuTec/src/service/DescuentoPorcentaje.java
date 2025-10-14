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
public class DescuentoPorcentaje  extends DescuentoDecorator {
    private final BigDecimal porcentaje;
    public DescuentoPorcentaje (Descuento base, BigDecimal porcentaje) {
        super(base); this.porcentaje = porcentaje;        
    }
    
    @Override public BigDecimal aplicar (BigDecimal preciobase) {
        BigDecimal base = super.aplicar(preciobase);
        return base.subtract(base.multiply(porcentaje));
    }
    @Override public String nombre() {
        return "Descuento" + porcentaje.multiply(new BigDecimal("100")) + "%";
    }
    
}
