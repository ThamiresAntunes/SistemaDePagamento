package br.edu.ifpb.ads.padroes.atv1.rpg.habilidades;

public class BolaDeFogo implements Habilidade {

    @Override
    public String getNome() {
        return "Bola de Fogo";
    }

    @Override
    public void executar() {
        System.out.println("Uma bola de fogo é lançada!");
    }

    @Override
    public Habilidade clone() {
        return new BolaDeFogo();
    }

    @Override
    public String toString() {
        return getNome();
    }
}