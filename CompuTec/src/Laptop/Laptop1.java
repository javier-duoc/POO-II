/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Laptop;

/**
 *
 * @author javie
 */
public class Laptop1 {
    private String TamañoPantalla;
    private String touch;
    private int CantidadUSB;
    private String CPU;
    private String HDD;
    private String RAM;
    private int PRECIO;

    public String getTamañoPantalla() {
        return TamañoPantalla;
    }

    public void setTamañoPantalla(String TamañoPantalla) {
        this.TamañoPantalla = TamañoPantalla;
    }

    public String getTouch() {
        return touch;
    }

    public void setTouch(String touch) {
        this.touch = touch;
    }

    public int getCantidadUSB() {
        return CantidadUSB;
    }

    public void setCantidadUSB(int CantidadUSB) {
        this.CantidadUSB = CantidadUSB;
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

    public int getPRECIO() {
        return PRECIO;
    }

    public void setPRECIO(int PRECIO) {
        this.PRECIO = PRECIO;
    }

    public int getSTOCK() {
        return STOCK;
    }

    public void setSTOCK(int STOCK) {
        this.STOCK = STOCK;
    }

    public Laptop1(String TamañoPantalla, String touch, int CantidadUSB, String CPU, String HDD, String RAM, int PRECIO, int STOCK) {
        this.TamañoPantalla = TamañoPantalla;
        this.touch = touch;
        this.CantidadUSB = CantidadUSB;
        this.CPU = CPU;
        this.HDD = HDD;
        this.RAM = RAM;
        this.PRECIO = PRECIO;
        this.STOCK = STOCK;
    }
    private int STOCK;
            
            
    
    
}
