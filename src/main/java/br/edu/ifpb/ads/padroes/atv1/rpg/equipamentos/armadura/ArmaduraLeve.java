package br.edu.ifpb.ads.padroes.atv1.rpg.equipamentos.armadura;

public class ArmaduraLeve implements Armadura {

    @Override
    public String getNome() {
        return "Armadura Leve";
    }

    @Override
    public int getDefesa() {
        return 10;
    }

    @Override
    public String getTipo() {
        return "Leve";
    }

    @Override
    public String toString() {
        return getNome() + " (Defesa: " + getDefesa() + ")";
    }
}
