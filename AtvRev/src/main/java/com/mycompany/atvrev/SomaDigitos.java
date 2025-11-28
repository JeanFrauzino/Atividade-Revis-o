/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.atvrev;

/**
 *
 * @author 1jean
 */
import java.util.Scanner;

public class SomaDigitos {

    public static int somaRecursiva(int n) {
        if (n < 10) {
            return n;
        }
        
        return (n % 10) + somaRecursiva(n / 10);
    }

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.print("Digite um número para somar seus dígitos: ");
        int numero = scanner.nextInt();

        int resultado = somaRecursiva(Math.abs(numero));

        System.out.println("A soma dos dígitos de " + numero + " é: " + resultado);
        
        scanner.close();
    }
}
