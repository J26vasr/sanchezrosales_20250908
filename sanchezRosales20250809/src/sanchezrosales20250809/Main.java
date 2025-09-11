/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package sanchezrosales20250809;

import java.util.Scanner;

/**
 *
 * @author Jeronica
 */
public class Main {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        int[] numeros = new int[5];

        // Entrada de datos
        System.out.println("Ingrese 5 números enteros (en desorden):");
        for (int i = 0; i < numeros.length; i++) {
            System.out.print("Número " + (i + 1) + ": ");
            numeros[i] = scanner.nextInt();
        }

        // Mostrar arreglo original
        System.out.print("\nNúmeros ingresados: ");
        for (int num : numeros) {
            System.out.print(num + " ");
        }
        System.out.println();

        // Algoritmo de la burbuja
        for (int i = 0; i < numeros.length - 1; i++) {
            for (int j = 0; j < numeros.length - 1 - i; j++) {
                if (numeros[j] > numeros[j + 1]) {
                    // Intercambio de valores
                    int temp = numeros[j];
                    numeros[j] = numeros[j + 1];
                    numeros[j + 1] = temp;
                }
            }
        }

        // Mostrar arreglo ordenado
        System.out.print("\nNúmeros ordenados (ascendente): ");
        for (int num : numeros) {
            System.out.print(num + " ");
        }

        scanner.close();
    }
}
