package Exercicio2;
public class ContaBancaria {
private String numeroConta;
private double saldo;
private String titular;


public ContaBancaria(String numeroConta, double saldo, String titular) {
this.numeroConta = numeroConta;
this.saldo = saldo;
this.titular = titular;
}


public String getNumeroConta() { return numeroConta; }
public double getSaldo() { return saldo; }
public String getTitular() { return titular; }


public void setSaldo(double saldo) { this.saldo = saldo; }


public void depositar(double valor) {
if (valor > 0) this.saldo += valor;
}


public boolean sacar(double valor) {
if (valor > 0 && saldo >= valor) {
saldo -= valor;
return true;
}
return false;
}
}
