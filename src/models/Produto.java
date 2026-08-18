package models;
// Representa um produto com nome, preço e estoque
public class Produto {
    private String nome;
    private double preco;
    private int estoque;

    // Construtor
    public Produto(String nome, double preco){
        this.nome = nome;
        this.preco = preco;
        this.estoque = 10; // valor padrão
    }
    public String getNome(){
        return nome;
    }
    public double getPreco(){
        return preco;
    }
    public int getEstoque(){
        return estoque;
    }
    // Reduz o estoque de forma segura
    public void reduzirEstoque(int quantidade){
        if (quantidade <= 0){
            throw new IllegalArgumentException("A quantidade deve ser maior que zero.");
        }
        if (quantidade > estoque){
            throw new IllegalArgumentException("Estoque insuficiente");
        }
        estoque -= quantidade;
    }
    // Aumenta o estoque
    public void aumentarEstoque(int quantidade){
        if (quantidade <= 0){
            throw new IllegalArgumentException("A quantidade deve ser maior que zero.");
        }
        estoque += quantidade;
    }
    // Representação em String
    @Override
    public String toString(){
        return nome + " - R$ " + String.format("%.2f", preco) + " (Estoque: " + estoque + ")";
    }
}
