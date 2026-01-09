package br.edu.ifpb.ads.padroes.atv1.rpg.habilidades;

public class ChuvaDeFlechas implements Habilidade {

    @Override
    public String getNome() {
        return "Chuva de Flechas";
    }

    @Override
    public void executar() {
        System.out.println("O arqueiro dispara uma chuva de flechas contra os inimigos!");
    }

    @Override
    public Habilidade clone() {
        return new ChuvaDeFlechas();
    }

    @Override
    public String toString() {
        return getNome();
    }
}
