package org.senai.exemplos;

// Superclasse
public abstract class Produto {
    private String nome;
    private double preco;

    public Produto(String nome, double preco) {
        this.nome = nome;
        this.preco = preco;
    }

    public double calcularDesconto(double percentual) {

        double desconto = preco *  (percentual/100);
        double novoValor=preco-desconto;
        return novoValor;
    }

    public void exibirInfo() {
        System.out.println("Produto: " + nome + " - Preço: " + preco);
    }
}
