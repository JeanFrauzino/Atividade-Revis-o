/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.atvrev;

/**
 *
 * @author 1jean
 */
import java.util.LinkedList;
import java.util.Queue;
import java.util.Scanner;

public class SistemaBancario {

    static class FilaAtendimento {
        private Queue<Integer> fila;

        public FilaAtendimento() {
            this.fila = new LinkedList<>();
        }

        public void enfileirar(int senha) {
            fila.add(senha);
            System.out.println("Senha " + senha + " adicionada à fila.");
        }

        public Integer desenfileirar() {
            if (estaVazia()) {
                System.out.println("Ninguém na fila.");
                return null;
            }
            return fila.poll();
        }

        public Integer frente() {
            return fila.peek();
        }

        public int tamanho() {
            return fila.size();
        }

        public boolean estaVazia() {
            return fila.isEmpty();
        }
    }

    // Teste do Sistema
    public static void main(String[] args) {
        FilaAtendimento banco = new FilaAtendimento();
        
        System.out.println("--- BANCO ---");
        banco.enfileirar(101);
        banco.enfileirar(102);
        banco.enfileirar(103);

        System.out.println("Clientes aguardando: " + banco.tamanho());
        System.out.println("Próximo a ser atendido: " + banco.frente());

        System.out.println("Atendendo: " + banco.desenfileirar());
        System.out.println("Atendendo: " + banco.desenfileirar());

        System.out.println("Clientes aguardando: " + banco.tamanho());
    }
}
