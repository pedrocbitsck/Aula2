package Exercicio8;
public class MainAluno {
public static void main(String[] args) {
Aluno a = new Aluno("Ana", "2025", new double[]{8.5, 7.0, 9.0});
System.out.println("Média: " + a.calcularMedia());
}
}