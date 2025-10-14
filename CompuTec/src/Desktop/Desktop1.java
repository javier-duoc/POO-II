/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Desktop;

import java.util.logging.Logger;

/**
 *
 * @author javie
 */
public class Desktop1 {
    public String DesktopID;
    public String PotenciaDePoder;

    public String getDesktopID() {
        return DesktopID;
    }

    public void setDesktopID(String DesktopID) {
        this.DesktopID = DesktopID;
    }
    private static final Logger LOG = Logger.getLogger(Desktop1.class.getName());

    public Desktop1(String DesktopID) {
        this.DesktopID = DesktopID;
    }
    private String FactorForma;
    private String CPU;
    private String HDD;

    public Desktop1(String PotenciaDePoder, String FactorForma, String CPU, String HDD, String RAM, int precio, int stock) {
        this.PotenciaDePoder = PotenciaDePoder;
        this.FactorForma = FactorForma;
        this.CPU = CPU;
        this.HDD = HDD;
        this.RAM = RAM;
        this.precio = precio;
        this.stock = stock;
    }
    private String RAM;
    private int precio;
    private int stock;

    public String getPotenciaDePoder() {
        return PotenciaDePoder;
    }

    public void setPotenciaDePoder(String PotenciaDePoder) {
        this.PotenciaDePoder = PotenciaDePoder;
    }

    public String getFactorForma() {
        return FactorForma;
    }

    public void setFactorForma(String FactorForma) {
        this.FactorForma = FactorForma;
    }

    public String getCPU() {
        return CPU;
    }

    public void setCPU(String CPU) {
        this.CPU = CPU;
    }

    public String getHDD() {
        return HDD;
    }

    public void setHDD(String HDD) {
        this.HDD = HDD;
    }

    public String getRAM() {
        return RAM;
    }

    public void setRAM(String RAM) {
        this.RAM = RAM;
    }

    public int getPrecio() {
        return precio;
    }

    public void setPrecio(int precio) {
        this.precio = precio;
    }

    public int getStock() {
        return stock;
    }

    public void setStock(int stock) {
        this.stock = stock;
    }

   
            
            
    
    
    
}
