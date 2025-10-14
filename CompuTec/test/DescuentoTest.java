
import service.Descuento;
import service.DescuentoBase;
import service.DescuentoPorcentaje;

/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

/**
 *
 * @author javie
 */
public class DescuentoTest {
    @Test
    public void PrimeraCompra15() {
        Descuento d =  new DescuentoPorcentaje (new DescuentoBase(), new BigDecimal("0.15"));
        
        BigDecimal out = d.aplicar(new BigDecimal("100.00"));
        
        
        assertEquals(0, outcompareTo(new BigDecimal("90.00")));
    }
        
        @Test
        public void sinDescuento_quedaIgual() {
        
        Descuento d = new DescuentoBase();
        
        BigDecimal out = d.aplicar(new BigDecimal("59.99"));
        
        assertEquals(0, out.compareTo(new, BigDecimal("59.99")));
    }
 }
    

