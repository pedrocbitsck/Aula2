package Exercicio11;
public class MainTelevisao {
public static void main(String[] args) {
Televisao tv = new Televisao(10, 5);
tv.aumentarVolume();
tv.trocarCanal(10);
System.out.println("Volume: " + tv.getVolume() + ", Canal: " + tv.getCanal());
}
}