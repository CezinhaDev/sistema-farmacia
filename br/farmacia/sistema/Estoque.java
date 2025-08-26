package br.farmacia.sistema;

public class Estoque {
    private String nome;
    private int id;
    private double quantidade;
    private double preco;

    public Estoque() {
    }


    public Estoque(String nome, int id, double quantidade, double preco) {
        this.nome = nome;
        this.id = id;
        this.quantidade = quantidade;
        this.preco = preco;
    }


    public String getNome() {
        return nome;
    }


    public void setNome(String nome) {
        this.nome = nome;
    }


    public int getId() {
        return id;
    }


    public void setId(int id) {
        this.id = id;
    }


    public double getQuantidade() {
        return quantidade;
    }


    public void setQuantidade(double quantidade) {
        this.quantidade = quantidade;
    }


    public double getPreco() {
        return preco;
    }


    public void setPreco(double preco) {
        this.preco = preco;
    }


    @Override
    public String toString() {
        return "Estoque [nome=" + nome + ", id=" + id + ", quantidade=" + quantidade + ", preco=" + preco + "]";
    }


    
    
}
