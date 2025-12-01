package Exercicio8;
public class Aluno {
private String nome;
private String matricula;
private double[] notas;


public Aluno(String nome, String matricula, double[] notas) {
this.nome = nome;
this.matricula = matricula;
this.notas = notas == null ? new double[0] : notas.clone();
}


public String getNome() { return nome; }
public String getMatricula() { return matricula; }
public double[] getNotas() { return notas.clone(); }


public double calcularMedia() {
if (notas.length == 0) return 0.0;
double soma = 0;
for (double n : notas) soma += n;
return soma / notas.length;
}
}