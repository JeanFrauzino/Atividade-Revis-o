/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.atvrev;

/**
 *
 * @author 1jean
 */
import java.util.LinkedList;
import java.util.Iterator;

public class SimuladorImpressora {

    static class Documento {
        String nome;
        int paginas;

        public Documento(String nome, int paginas) {
            this.nome = nome;
            this.paginas = paginas;
        }

        @Override
        public String toString() {
            return nome + " (" + paginas + " pgs)";
        }
    }

    static class FilaImpressao {
        private LinkedList<Documento> fila;

        public FilaImpressao() {
            this.fila = new LinkedList<>();
        }

        public void adicionarDocumento(String nome, int paginas) {
            fila.add(new Documento(nome, paginas));
            System.out.println("Adicionado: " + nome);
        }

        public void processarProximo() {
            if (!fila.isEmpty()) {
                Documento doc = fila.removeFirst();
                System.out.println("Imprimindo: " + doc.nome);
            } else {
                System.out.println("Nenhum documento para imprimir.");
            }
        }

        public void cancelarDocumento(String nomeAlvo) {
       
            Iterator<Documento> it = fila.iterator();
            boolean achou = false;
            while (it.hasNext()) {
                Documento doc = it.next();
                if (doc.nome.equals(nomeAlvo)) {
                    it.remove();
                    achou = true;
                    System.out.println("Cancelado: " + nomeAlvo);
                    break;
                }
            }
            if (!achou) System.out.println("Documento não encontrado: " + nomeAlvo);
        }

        public void mostrarFila() {
            System.out.println("\n--- Fila de Impressão ---");
            for (Documento doc : fila) {
                System.out.println(doc);
            }
        }

        public void totalPaginas() {
            int total = 0;
            for (Documento doc : fila) {
                total += doc.paginas;
            }
            System.out.println("Total de páginas na fila: " + total);
        }
    }

    public static void main(String[] args) {
        FilaImpressao impressora = new FilaImpressao();

        impressora.adicionarDocumento("TCC.pdf", 50);
        impressora.adicionarDocumento("Receita.txt", 1);
        impressora.adicionarDocumento("Foto.jpg", 1);

        impressora.mostrarFila();
        impressora.totalPaginas();

        impressora.cancelarDocumento("Receita.txt");
        impressora.processarProximo();
        
        impressora.mostrarFila();
    }
}
