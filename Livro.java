package Exercicio4;
public class Livro {

    private String titulo;
    private String autor;
    private int anoPublicacao;
    private boolean disponivel;


    public Livro(String titulo, String autor) {
        this(titulo, autor, -1);
}


public Livro(String titulo, String autor, int anoPublicacao) {
this.titulo = titulo;
this.autor = autor;
this.anoPublicacao = anoPublicacao;
this.disponivel = true;
}


public String getTitulo() { return titulo; }
public String getAutor() { return autor; }
public int getAnoPublicacao() { return anoPublicacao; }
public boolean isDisponivel() { return disponivel; }


public void setDisponivel(boolean disponivel) { this.disponivel = disponivel; }


public boolean emprestar() {
if (disponivel) { disponivel = false; return true; }
return false;
}


public void devolver() { disponivel = true; }
}
