/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Command;



import Controller.ClienteController;
import model.Cliente;

public class CrearClienteCommand implements Command {
    private final ClienteController controller;
    private final Cliente cliente;
    
    public CrearClienteCommand (ClienteController c, Cliente cli) {
        this.controller = c; this.cliente = cli;
    }
    
    public void execute() {
        controller.crear(cliente);
    }
    
}
