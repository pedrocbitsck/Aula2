package Exercicio9;
public class MainFuncionario {
public static void main(String[] args) {
Funcionario f = new Funcionario("Carlos", 3000, "TI");
f.aumentarSalario(10);
System.out.println("Salário novo: " + f.getSalario());
}
}