package Exercicio5;

public class MainProduto {
public static void main(String[] args) {
Produto p = new Produto("Caneta", 2.5, 10);
boolean ok = p.comprar(3);
System.out.println("Compra ok: " + ok + ", estoque restante: " + p.getQuantidadeEmEstoque());
}
}