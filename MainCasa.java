package Exercicio14;

import java.util.Scanner;

public class MainCasa {
     public static void main (System[] args){
         Scanner sc = new Scanner(System.in);
         
         System.out.println("Digite o nome do proprietário: ");
         String nomeProprietario = sc.nextLine();
         
         System.out.println("Digite o numero de casas: ");
         int numeroCasa = sc.nextInt();
         sc.nextLine();
         
         System.out.println("Digite a cor da casa: ");
         String corCasa = sc.nextLine();
         
         Pessoa p1 = new Pessoa(nomeProprietario);
         Casa c1 = new Casa(numeroCasa,corCasa,p1);
         
         System.out.println("\n --- Dados da Casa ---");
         System.out.println("Número da casa: "+c1.getNumero());
         System.out.println("Cor da casa: "+c1.getCor());
         System.out.println("Proprietario: "+p1.getProprietario().getNome());
     }
}
