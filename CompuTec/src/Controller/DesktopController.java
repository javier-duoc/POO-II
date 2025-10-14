/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Controller;

import Desktop.Desktop1;
import dao.DesktopDao;
import java.util.List;
import model.Desktop;

/**
 *
 * @author javie
 */
public class DesktopController  {
    private final Desktop1 dao  = new Desktop1();
    
    public void crear (Desktop1 d) {
        dao.crear(1);
    }
    
    public List<Desktop1> listar() {
        return dao.listar();        
    }
    
    public void actualizar (Desktop1 d) {
        dao.actualizar();
    }
    
    public void eliminar (int rut) {
        dao.eliminar(rut);
    }
}
    

