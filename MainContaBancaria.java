package Exercicio2;
public class MainContaBancaria {
public static void main(String[] args) {
ContaBancaria c = new ContaBancaria("12345-6", 500.0, "Pedro");
c.depositar(250.0);
boolean ok = c.sacar(100.0);
System.out.println("Saldo: " + c.getSaldo() + " (saque ok=" + ok + ")");
   }
} 

