/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Controlador;

import Modelo.NumeroModeloNotas;
import Vista.VistaNotas;
/**
 *
 * @author Cristian
 */
public class PedirNota {
        public static void main(String[] args) {
        // Instanciar
        NumeroModeloNotas modelo = new NumeroModeloNotas();
        VistaNotas vista = new VistaNotas();
      
        int n1 = vista.pedirNota("primer");
      
        // Ejecutamos la lógica del negocio
        modelo.setNota(n1);
        
      
        String resultado = modelo.ClasificarNotas();
        vista.mostrarResultado(resultado);
        
    }
    
    
}
