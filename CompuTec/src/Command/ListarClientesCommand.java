/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Command;

import Controller.ClienteController;


public class ListarClientesCommand  implements Command {
    private final ClienteController controller;
    
    public ListarClientesCommand (ClienteController c) {
        this.controller = c;        
    }
    public void execute() {
        controller.listar();
    }
    
}
