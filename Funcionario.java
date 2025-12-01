package Exercicio9;
public class Funcionario {
    
private String nome;
private double salario;
private String departamento;


public Funcionario(String nome, double salario, String departamento) {
this.nome = nome;
this.salario = salario;
this.departamento = departamento;
}


public String getNome() { return nome; }
public double getSalario() { return salario; }
public String getDepartamento() { return departamento; }


public void setSalario(double salario) { this.salario = salario; }
public void setDepartamento(String departamento) { this.departamento = departamento; }


public void aumentarSalario(double percentual) {
if (percentual > 0) this.salario += salario * percentual / 100.0;
}
}