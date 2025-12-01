package Exercicio5;
public class Produto {

    private String nome;
    private double preco;
    private int quantidadeEmEstoque;


public Produto(String nome, double preco, int quantidadeEmEstoque) {
    this.nome = nome;
    this.preco = preco;
    this.quantidadeEmEstoque = quantidadeEmEstoque;
}


public String getNome() { return nome; }
public double getPreco() { return preco; }
public int getQuantidadeEmEstoque() { return quantidadeEmEstoque; }


public void setPreco(double preco) { this.preco = preco; }
public void setQuantidadeEmEstoque(int q) { this.quantidadeEmEstoque = q; }


public boolean comprar(int quantidade) {
if (quantidade <= 0) return false;
if (quantidadeEmEstoque >= quantidade) {
quantidadeEmEstoque -= quantidade;
return true;
     }
return false;
   }
}