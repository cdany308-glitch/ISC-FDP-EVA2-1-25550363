/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package eva2_examen;

import java.util.Scanner;

/**
 *
 * @author acer
 */
public class EVA2_EXAMEN {

    
    public static void main(String[] args) {
        int natacion, ciclismo, carrera;
        int tiempotot;
        Scanner captu = new Scanner(System.in);
        System.out.println();
        natacion = captu.nextInt();
         System.out.println();
        ciclismo = captu.nextInt();
         System.out.println();
        carrera= captu.nextInt();
        
        tiempotot = natacion + ciclismo + carrera;
        if ((tiempotot < 120 ) && (natacion <60)&&(ciclismo<60)&&(carrera<60))
            System.out.println("Excelente");
        else if ((tiempotot < 150 ) && (natacion <70)&&(ciclismo<70)&&(carrera<70))
            System.out.println("buena");
        else
            System.out.println("regular");
    }
    
}
