package br.edu.ifpb.ads.padroes.atv1.rpg.habilidades;

public class TiroPreciso implements Habilidade {

    @Override
    public String getNome() {
        return "Tiro Preciso";
    }

    @Override
    public void executar() {
        System.out.println("O arqueiro dispara um tiro certeiro!");
    }

    @Override
    public Habilidade clone() {
        return new TiroPreciso();
    }

    @Override
    public String toString() {
        return getNome();
    }
}