package br.edu.ifpb.ads.padroes.atv1.rpg.habilidades;

public class AgilidadeElfica implements Habilidade {

    @Override
    public String getNome() {
        return "Agilidade Élfica";
    }

    @Override
    public void executar() {
        System.out.println("O elfo se move com extrema rapidez!");
    }

    @Override
    public Habilidade clone() {
        return new AgilidadeElfica();
    }

    @Override
    public String toString() {
        return getNome();
    }
}