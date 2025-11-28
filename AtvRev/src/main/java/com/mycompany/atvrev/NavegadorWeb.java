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

public class NavegadorWeb {

    static class Historico {
        private Stack<String> urls;

        public Historico() {
            this.urls = new Stack<>();
        }

        public void visitarPagina(String url) {
            urls.push(url);
            System.out.println("Visitando: " + url);
        }

        public void voltar() {
            if (urls.isEmpty()) {
                System.out.println("Histórico vazio.");
                return;
            }
            String removida = urls.pop();
            System.out.println("Saindo de: " + removida);
            
            if (!urls.isEmpty()) {
                System.out.println("Página atual: " + urls.peek());
            } else {
                System.out.println("Você está na página inicial (histórico vazio).");
            }
        }

        public void paginaAtual() {
            if (urls.isEmpty()) {
                System.out.println("Nenhuma página aberta.");
            } else {
                System.out.println("Atualmente em: " + urls.peek());
            }
        }

        public void exibirHistorico() {
            System.out.println("\n--- Histórico (Topo é o atual) ---");
            for (int i = urls.size() - 1; i >= 0; i--) {
                System.out.println(urls.get(i));
            }
        }

        public void limparHistorico() {
            urls.clear();
            System.out.println("Histórico limpo.");
        }
    }

    public static void main(String[] args) {
        Historico browser = new Historico();

        browser.visitarPagina("google.com");
        browser.visitarPagina("stackoverflow.com");
        browser.visitarPagina("github.com");

        browser.paginaAtual();
        browser.exibirHistorico();

        System.out.println("\n--- Clicando em Voltar ---");
        browser.voltar(); 
        
        browser.limparHistorico();
        browser.exibirHistorico();
    }
}
