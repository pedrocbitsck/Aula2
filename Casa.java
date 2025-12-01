package Exercicio14;
public class Casa {
    private int numero;
    private String cor;
    private Pessoa propriedade;

    public Casa(int numero, String cor, Pessoa propriedade) {
        this.numero = numero;
        this.cor = cor;
        this.propriedade = propriedade;
    }

    public int getNumero() {
        return numero;
    }

    public String getCor() {
        return cor;
    }

    public Pessoa getPropriedade() {
        return propriedade;
    }

    public void setNumero(int numero) {
        this.numero = numero;
    }

    public void setCor(String cor) {
        this.cor = cor;
    }

    public void setPropriedade(Pessoa propriedade) {
        this.propriedade = propriedade;
    } 
}
     class Pessoa {

          private String nome;

        public Pessoa(String nome) {
            this.nome = nome;
        }

        public String getNome() {
            return nome;
        }

        public void setNome(String nome) {
            this.nome = nome;
        }
    }

