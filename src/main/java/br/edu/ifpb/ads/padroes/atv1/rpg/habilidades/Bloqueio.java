package br.edu.ifpb.ads.padroes.atv1.rpg.habilidades;

public class Bloqueio implements Habilidade {

    @Override
    public String getNome() {
        return "Bloqueio";
    }

    @Override
    public void executar() {
        System.out.println("O personagem bloqueia o ataque inimigo!");
    }

    @Override
    public Habilidade clone() {
        return new Bloqueio();
    }

    @Override
    public String toString() {
        return getNome();
    }
}
