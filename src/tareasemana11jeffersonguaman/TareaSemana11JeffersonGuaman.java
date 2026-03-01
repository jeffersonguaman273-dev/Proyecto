/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package tareasemana11jeffersonguaman;

import java.util.Scanner;

/**
 *
 * @author USER
 */
public class TareaSemana11JeffersonGuaman {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
       Scanner sc = new Scanner(System.in);
       int [][] matriz = new int [5][5];
       
       for (int fila = 0; fila < 5; fila++){
           for(int columna = 0; columna < 5; columna++){
               System.out.println("Ingrese el valor["+fila+"]["+columna + "]: ");
               matriz[fila][columna]=sc.nextInt();
           }
       }
               System.out.println("resultado matriz");
               for (int fila = 0; fila <5; fila++){
                   for (int columna = 0; columna <5 ; columna++){
                   System.out.print(matriz[fila][columna]+"\t");
                   }
               
                   System.out.println();
               }
               sc.close();
    }
}

                           
               
               
           
       
       
    
    

