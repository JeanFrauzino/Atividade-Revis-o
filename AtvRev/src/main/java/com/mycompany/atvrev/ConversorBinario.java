/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.atvrev;

/**
 *
 * @author 1jean
 */
import java.util.Stack;
import java.util.Scanner;

public class ConversorBinario {

    static class PilhaBinaria {
        private Stack<Integer> pilha;

        public PilhaBinaria() {
            this.pilha = new Stack<>();
        }

        public void empilhar(int elemento) {
            pilha.push(elemento);
        }

        public int desempilhar() {
            return pilha.pop();
        }

        public boolean estaVazia() {
            return pilha.isEmpty();
        }
    }

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        PilhaBinaria minhaPilha = new PilhaBinaria();

        System.out.print("Digite um número decimal inteiro positivo: ");
        int numero = scanner.nextInt();
        int n = numero;

        // Lógica de conversão
        if (numero == 0) {
            System.out.println("Binário: 0");
        } else {
            while (numero > 0) {
                int resto = numero % 2;
                minhaPilha.empilhar(resto);
                numero = numero / 2;
            }

            System.out.print("O número " + n + " em binário é: ");
            while (!minhaPilha.estaVazia()) {
                System.out.print(minhaPilha.desempilhar());
            }
            System.out.println();
        }
        
        scanner.close();
    }
}