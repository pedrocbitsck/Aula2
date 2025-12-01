package Exercicio12;
public class MainPorta {
public static void main(String[] args) {
Porta porta = new Porta(false, "Branca");
porta.abrir();
System.out.println("Porta aberta? " + porta.isAberta());
}
}