package br.edu.ifpb.ads.padroes.atv1.rpg.equipamentos.arma;

public class Arco implements Arma {

    @Override
    public String getNome() {
        return "Arco";
    }

    @Override
    public int getDano() {
        return 20;
    }

    @Override
    public String getTipo() {
        return "Distância";
    }

    @Override
    public String toString() {
        return getNome() + " (Dano: " + getDano() + ")";
    }
}
