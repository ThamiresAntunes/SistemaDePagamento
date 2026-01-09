package br.edu.ifpb.ads.padroes.atv1.rpg.habilidades;

public class GolpeDuplo implements Habilidade {

    @Override
    public String getNome() {
        return "Golpe Duplo";
    }

    @Override
    public void executar() {
        System.out.println("O guerreiro desfere dois golpes rápidos!");
    }

    @Override
    public Habilidade clone() {
        return new GolpeDuplo();
    }

    @Override
    public String toString() {
        return getNome();
    }
}