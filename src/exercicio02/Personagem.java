package exercicio02;

public class Personagem {
    private String nome;

    public Personagem(String nome) {
        this.nome = nome;
    }

    public void dizerNome(){
        System.out.println("Meu nome é " + nome);
    }

    public void atacar(){
        System.out.println(nome + " atacou");
    }
}
