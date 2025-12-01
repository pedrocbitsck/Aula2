package Exercicio12;
public class Porta {
private boolean aberta;
private String cor;


public Porta(boolean aberta, String cor) { this.aberta = aberta; this.cor = cor; }
public boolean isAberta() { return aberta; }
public String getCor() { return cor; }
public void setAberta(boolean aberta) { this.aberta = aberta; }
public void setCor(String cor) { this.cor = cor; }
public void abrir() { aberta = true; }
public void fechar() { aberta = false; }
}