/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package javaapplication1;

import java.util.Scanner;

/**
 *
 * @author 32614169
 */
public class JavaApplication1 {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        Scanner entrada = new Scanner (System.in);
        int[][] matriz; 
        matriz = new int [3][2];
        int [] somalinhas = new int[3];
        
        for(int i=0; i<matriz.length; i++){
            System.out.println("Linha "+i);
            somalinhas [i] = 0;
            for(int j = 0; j<matriz.length; j++){
             System.out.println("Coluna "+j);
             matriz[i][j] = entrada.nextInt();
             somalinhas[i] += matriz[i][j];
            }
        }
       System.out.println("Matriz " );
        for(int i=0; i<3; i++){
            System.out.print("\n");
            for(int j=0;j< 2;j++){
                System.out.print("\t");
            }
        }
    }
    
}
