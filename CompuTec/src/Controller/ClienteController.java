/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Controller;

import dao.ClienteDao;
import java.util.List;
import model.Cliente;

/**
 *
 * @author javie
 */
public class ClienteController {
    private final ClienteDao dao = new ClienteDao();
    
    public void crear (Cliente c) {
        dao.crear(c);
    }
    
    public List<Cliente> listar() {
        return dao.listar();
    }
    
    public void actualizar (Cliente c) {
        dao.actualizar(c);
    }
    
    public void eliminar (int rut) {
        dao.eliminar(rut);
    }
    
}
