package Exercicio4;

public class MainLivro {
public static void main(String[] args) {
    
   Livro l = new Livro("O Alquimista", "Paulo Coelho", 1988);
   System.out.println("Disponível? " + l.isDisponivel());
   l.emprestar();
   System.out.println("Disponível? " + l.isDisponivel());
   l.devolver();
   System.out.println("Disponível? " + l.isDisponivel());
   }
}
