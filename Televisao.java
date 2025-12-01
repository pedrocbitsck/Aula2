package Exercicio11;
public class Televisao {
private int volume;
private int canal;


public Televisao(int volume, int canal) {
this.volume = volume; this.canal = canal;
}


public int getVolume() { return volume; }
public int getCanal() { return canal; }
public void setVolume(int volume) { this.volume = volume; }
public void setCanal(int canal) { this.canal = canal; }


public void aumentarVolume() { volume++; }
public void diminuirVolume() { if (volume > 0) volume--; }
public void trocarCanal(int novoCanal) { canal = novoCanal; }
}