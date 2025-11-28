/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.atvrev;

/**
 *
 * @author 1jean
 */
public class EditorTextoSimples {

    static class No {
        String linha;
        No anterior;
        No proximo;

        public No(String linha) {
            this.linha = linha;
            this.anterior = null;
            this.proximo = null;
        }
    }

    // Lista Duplamente Encadeada
    static class ListaDupla {
        private No inicio;
        private No fim;
        private int tamanho;

        public ListaDupla() {
            this.inicio = null;
            this.fim = null;
            this.tamanho = 0;
        }

        public void inserirInicio(String texto) {
            No novo = new No(texto);
            if (inicio == null) {
                inicio = fim = novo;
            } else {
                novo.proximo = inicio;
                inicio.anterior = novo;
                inicio = novo;
            }
            tamanho++;
        }

        public void inserirFim(String texto) {
            No novo = new No(texto);
            if (inicio == null) {
                inicio = fim = novo;
            } else {
                fim.proximo = novo;
                novo.anterior = fim;
                fim = novo;
            }
            tamanho++;
        }

        public void inserirPosicao(int pos, String texto) {
            if (pos <= 0) {
                inserirInicio(texto);
                return;
            }
            if (pos >= tamanho) {
                inserirFim(texto);
                return;
            }

            No atual = inicio;
            for (int i = 0; i < pos; i++) {
                atual = atual.proximo;
            }

            No novo = new No(texto);
            No anterior = atual.anterior;

            // Ajustando ponteiros
            anterior.proximo = novo;
            novo.anterior = anterior;
            novo.proximo = atual;
            atual.anterior = novo;
            tamanho++;
        }

        public void remover(int pos) {
            if (pos < 0 || pos >= tamanho || inicio == null) return;

            // Remoção única
            if (tamanho == 1) {
                inicio = fim = null;
                tamanho--;
                return;
            }

            // Remoção Início
            if (pos == 0) {
                inicio = inicio.proximo;
                inicio.anterior = null;
                tamanho--;
                return;
            }

            // Remoção Fim
            if (pos == tamanho - 1) {
                fim = fim.anterior;
                fim.proximo = null;
                tamanho--;
                return;
            }

            // Remoção Meio
            No atual = inicio;
            for (int i = 0; i < pos; i++) {
                atual = atual.proximo;
            }
            atual.anterior.proximo = atual.proximo;
            atual.proximo.anterior = atual.anterior;
            tamanho--;
        }

        public void exibirFrente() {
            System.out.println("--- Documento (Início -> Fim) ---");
            No atual = inicio;
            int i = 0;
            while (atual != null) {
                System.out.println((i++) + ": " + atual.linha);
                atual = atual.proximo;
            }
        }

        public void exibirTras() {
            System.out.println("--- Documento (Fim -> Início) ---");
            No atual = fim;
            while (atual != null) {
                System.out.println(atual.linha);
                atual = atual.anterior;
            }
        }
    }

    public static void main(String[] args) {
        ListaDupla editor = new ListaDupla();
        
        editor.inserirFim("Olá, mundo.");
        editor.inserirFim("Esta é a segunda linha.");
        editor.inserirInicio("TÍTULO DO DOCUMENTO");
        editor.inserirPosicao(2, "--- Linha inserida no meio ---");

        editor.exibirFrente();
        
        System.out.println("\nRemovendo linha 1...");
        editor.remover(1);
        
        editor.exibirFrente();
        System.out.println();
        editor.exibirTras();
    }
}
