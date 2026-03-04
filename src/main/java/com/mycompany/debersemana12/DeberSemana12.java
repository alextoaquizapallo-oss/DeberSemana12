/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package com.mycompany.debersemana12;

import java.util.Scanner;

/**
 *
 * @author alext
 */
public class DeberSemana12 {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        // 1. Crear matriz asientos 3x4
        int[][] asientos = new int[3][4];
        
        // Usamos try-with-resources para que NetBeans NO marque amarillo en la fila 23
        try (Scanner teclado = new Scanner(System.in)) {
            
            // 2. Pedir fila y columna
            System.out.println("Ingrese fila (0 a 2):");
            int f = teclado.nextInt();
            
            System.out.println("Ingrese columna (0 a 3):");
            int c = teclado.nextInt();
            
            // 3. Marcar el asiento como reservado
            // Validamos para evitar que el programa se rompa si pones números mal
            if (f >= 0 && f < 3 && c >= 0 && c < 4) {
                asientos[f][c] = 1;
            }
            
            // 4. Mostrar el estado de la sala
            System.out.println("Estado de la sala:");
            for (int i = 0; i < 3; i++) {
                for (int j = 0; j < 4; j++) {
                    System.out.print(asientos[i][j] + " ");
                }
                System.out.println();
            }
        } // Aquí se cierra el scanner automáticamente y desaparece el amarillo
    }
}