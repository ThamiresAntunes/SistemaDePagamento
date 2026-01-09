package br.edu.ifpb.ads.padroes.atv1.rpg.equipamentos.armadura;

public class Tunica implements Armadura {

    @Override
    public String getNome() {
        return "Túnica Mágica";
    }

    @Override
    public int getDefesa() {
        return 5;
    }

    @Override
    public String getTipo() {
        return "Mágica";
    }

    @Override
    public String toString() {
        return getNome() + " (Defesa: " + getDefesa() + ")";
    }
}
