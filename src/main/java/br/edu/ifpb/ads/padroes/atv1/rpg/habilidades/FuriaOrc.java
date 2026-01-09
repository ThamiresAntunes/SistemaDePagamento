package br.edu.ifpb.ads.padroes.atv1.rpg.habilidades;

public class FuriaOrc implements Habilidade{
    @Override
    public String getNome() {
        return "Fúria Orc";
    }

    @Override
    public void executar() {
        System.out.println("O orc entra em fúria, aumentando seu poder de ataque!");
    }

    @Override
    public Habilidade clone() {
        return new FuriaOrc();
    }

    @Override
    public String toString() {
        return getNome();
    }
}
