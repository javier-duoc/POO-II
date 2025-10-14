/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Desktop;

/**
 *
 * @author javie
 */
public class Desktop2 {
     private String PotenciDePoder;
    private String FactorForma;
    private String CPU;
    private String HDD;
    private String RAM;
    private int precio;
    private int stock;

    public String getPotenciDePoder() {
        return PotenciDePoder;
    }

    public void setPotenciDePoder(String PotenciDePoder) {
        this.PotenciDePoder = PotenciDePoder;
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

    public Desktop2(String PotenciDePoder, String FactorForma, String CPU, String HDD, String RAM, int precio, int stock) {
        this.PotenciDePoder = PotenciDePoder;
        this.FactorForma = FactorForma;
        this.CPU = CPU;
        this.HDD = HDD;
        this.RAM = RAM;
        this.precio = precio;
        this.stock = stock;
    }
    
    
}
