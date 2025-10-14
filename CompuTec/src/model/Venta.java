/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package model;

import java.time.LocalDateTime;

/**
 *
 * @author javie
 */
public class Venta {
    private int rut;
    private String nombreCompleto;
    private LocalDateTime fecha;
    private int precioBase;
    private int precioFinal;

    public int getRut() {
        return rut;
    }

    public void setRut(int rut) {
        this.rut = rut;
    }

    public String getNombreCompleto() {
        return nombreCompleto;
    }

    public void setNombreCompleto(String nombreCompleto) {
        this.nombreCompleto = nombreCompleto;
    }

    public LocalDateTime getFecha() {
        return fecha;
    }

    public void setFecha(LocalDateTime fecha) {
        this.fecha = fecha;
    }

    public int getPrecioBase() {
        return precioBase;
    }

    public void setPrecioBase(int precioBase) {
        this.precioBase = precioBase;
    }

    public int getPrecioFinal() {
        return precioFinal;
    }

    public void setPrecioFinal(int precioFinal) {
        this.precioFinal = precioFinal;
    }

    public Venta(int rut, String nombreCompleto, LocalDateTime fecha, int precioBase, int precioFinal) {
        this.rut = rut;
        this.nombreCompleto = nombreCompleto;
        this.fecha = fecha;
        this.precioBase = precioBase;
        this.precioFinal = precioFinal;
    }

    public Venta() {
    }
    
}
