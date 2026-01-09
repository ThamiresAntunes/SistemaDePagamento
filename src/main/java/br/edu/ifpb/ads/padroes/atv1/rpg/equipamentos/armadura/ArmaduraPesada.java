package br.edu.ifpb.ads.padroes.atv1.rpg.equipamentos.armadura;

public class ArmaduraPesada implements Armadura {

    @Override
    public String getNome() {
        return "Armadura Pesada";
    }

    @Override
    public int getDefesa() {
        return 20;
    }

    @Override
    public String getTipo() {
        return "Pesada";
    }

    @Override
    public String toString() {
        return getNome() + " (Defesa: " + getDefesa() + ")";
    }
}

