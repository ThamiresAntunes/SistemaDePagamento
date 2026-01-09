package br.edu.ifpb.ads.padroes.atv1.rpg.equipamentos.arma;

public class Espada implements Arma {

    @Override
    public String getNome() {
        return "Espada";
    }

    @Override
    public int getDano() {
        return 25;
    }

    @Override
    public String getTipo() {
        return "Corpo a corpo";
    }

    @Override
    public String toString() {
        return getNome() + " (Dano: " + getDano() + ")";
    }
}
