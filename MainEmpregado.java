package Exercicio15;

public class MainEmpregado {
public static void main(String[] args) {
Empregado e = new Empregado("João", "Analista", 4000);
System.out.println("Bônus: " + e.calcularBonus());
}
}