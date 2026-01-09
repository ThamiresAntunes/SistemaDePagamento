package br.edu.ifpb.ads.padroes.atv1.rpg.equipamentos.arma;

public class Cajado implements Arma {

    @Override
    public String getNome() {
        return "Cajado Mágico";
    }

    @Override
    public int getDano() {
        return 15;
    }

    @Override
    public String getTipo() {
        return "Mágico";
    }

    @Override
    public String toString() {
        return getNome() + " (Dano: " + getDano() + ")";
    }
}
