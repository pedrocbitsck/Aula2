package Exercicio16;

public class MainAviao {
public static void main(String[] args) {
Aviao av = new Aviao("Boeing 737", 189, 850.0);
System.out.println(av.getModelo() + " - capacidade: " + av.getCapacidadePassageiros());
}
}