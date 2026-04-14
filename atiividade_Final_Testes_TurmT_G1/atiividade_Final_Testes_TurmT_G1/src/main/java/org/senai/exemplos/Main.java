package org.senai.exemplos;

// Classe principal
public class Main {
    public static void main(String[] args) {
        ProdutoEletronico p1 = new ProdutoEletronico ("xbox",1100,12);
        p1.exibirInfo();
        System.out.println(p1.calcularDesconto(10));
        p1.exibirGarantia();

        ProdutoEletronico p2 = new ProdutoEletronico("Xbox", 2000,12);
        p1.exibirInfo();
        p2.exibirGarantia();

         }
}