/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package Vista;

/**
 *
 * @author Cristian
 */

import java.util.Scanner;

public class VistaNotas {
    
    private final Scanner scanner;
   
    public VistaNotas() {
        scanner = new Scanner(System.in);
    }
    public int pedirNota(String orden){
        System.out.println ("Ingresa la nota del 0 al 10: ");
        return scanner.nextInt();
    }
    public void mostrarResultado(String clasificacion) {
        System.out.println("<...........................>");
        System.out.println(clasificacion);
        System.out.println("<...........................>");
    }
}
