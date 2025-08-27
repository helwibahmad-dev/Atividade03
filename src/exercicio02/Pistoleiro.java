package exercicio02;

public class Pistoleiro extends Personagem {
    public Pistoleiro(String nome) {
        super(nome);
    }
    @Override
    public void atacar(){
        System.out.println("O pistoleiro atirou");
    }
    public void atirar(){
        System.out.println("POWWW");
    }
}
