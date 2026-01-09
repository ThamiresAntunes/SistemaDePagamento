package br.edu.ifpb.ads.padroes.atv1.rpg.habilidades;

public class Cura implements Habilidade {

    @Override
    public String getNome() {
        return "Cura";
    }

    @Override
    public void executar() {
        System.out.println("O personagem lança um feitiço de cura!");
    }

    @Override
    public Habilidade clone() {
        return new Cura();
    }

    @Override
    public String toString() {
        return getNome();
    }
}
