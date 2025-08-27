package exercicio02;

public class Principal {
    public static void main(String[] args){
        Personagem p1 = new Personagem("Pistoleiro");
        Pistoleiro pistoleiro = new Pistoleiro("Clyde");
        Sniper sniper = new Sniper("Bonnie");

        p1.dizerNome();
        p1.atacar();

        pistoleiro.dizerNome();
        pistoleiro.atacar();
        pistoleiro.atirar();

        sniper.dizerNome();
        sniper.mirar();
        sniper.atacar();
    }

}
