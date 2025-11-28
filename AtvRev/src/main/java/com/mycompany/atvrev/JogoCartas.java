/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.atvrev;

/**
 *
 * @author 1jean
 */
import java.util.Collections;
import java.util.Deque;
import java.util.LinkedList;
import java.util.List;

public class JogoCartas {

    static class BaralhoDeque {
       
        private LinkedList<String> cartas; 

        public BaralhoDeque() {
            this.cartas = new LinkedList<>();
        }

        public void inserirInicio(String carta) {
            cartas.addFirst(carta);
        }

        public void inserirFim(String carta) {
            cartas.addLast(carta);
        }

        public String removerInicio() {
            if (estaVazio()) return null;
            return cartas.removeFirst();
        }

        public String removerFim() {
            if (estaVazio()) return null;
            return cartas.removeLast();
        }

        public String frente() {
            return cartas.peekFirst();
        }

        public String tras() {
            return cartas.peekLast();
        }

        public boolean estaVazio() {
            return cartas.isEmpty();
        }

        // Simula "comprar" do topo
        public void comprar() {
            String carta = removerInicio();
            if (carta != null) {
                System.out.println("Você comprou: " + carta);
            } else {
                System.out.println("Baralho vazio!");
            }
        }

        public void embaralhar() {
            Collections.shuffle(cartas);
            System.out.println("Baralho embaralhado!");
        }

        public void mostrarBaralho() {
            System.out.println("Baralho: " + cartas);
        }
    }

    public static void main(String[] args) {
        BaralhoDeque jogo = new BaralhoDeque();

        // Adicionando cartas
        jogo.inserirFim("A Copas");
        jogo.inserirFim("2 Espadas");
        jogo.inserirFim("K Ouros");
        jogo.inserirInicio("J Paus"); 

        jogo.mostrarBaralho();
        
        System.out.println("Topo: " + jogo.frente());
        System.out.println("Fundo: " + jogo.tras());

        jogo.embaralhar();
        jogo.mostrarBaralho();

        jogo.comprar(); 
        
        System.out.println("Descartando 'Coringa' no final...");
        jogo.inserirFim("Coringa");
        
        jogo.mostrarBaralho();
    }
}
