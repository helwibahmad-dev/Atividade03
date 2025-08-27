package exercicio02;

public class Sniper extends Personagem{
    public Sniper(String nome) {
        super(nome);
    }

    @Override
    public void atacar(){
        System.out.println("O sniper atirou de longa distancia");
    }
    public void mirar(){
        System.out.println("O sniper esta mirando");
    }
}
