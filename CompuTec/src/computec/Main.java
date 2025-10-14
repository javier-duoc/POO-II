/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package computec;

import View.JFrameView;
import database.DatabaseConnection;




/**
 *
 * @author javie
 */
public class Main {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        if (DatabaseConnection.get() != null) {
            System.out.println("Conectado a la BD");
            
            java.awt.EventQueue.invokeLater(new Runnable() {
            public void run() {
                new JFrameView().setVisible(true);
            }
        });
        } else {
            System.out.println("Error al conectar cpn la base de datos");
            System.exit(1);
}
        
    }
    
}
