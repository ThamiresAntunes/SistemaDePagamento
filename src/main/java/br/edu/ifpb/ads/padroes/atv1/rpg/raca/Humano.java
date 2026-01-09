package br.edu.ifpb.ads.padroes.atv1.rpg.raca;

import br.edu.ifpb.ads.padroes.atv1.rpg.habilidades.Habilidade;
import br.edu.ifpb.ads.padroes.atv1.rpg.personagem.Atributos;

import java.util.Collections;
import java.util.List;

public class Humano implements Raca {

    @Override
    public String getNome() {
        return "Humano";
    }

    @Override
    public Atributos bonusInicial() {
        return new Atributos(2, 2, 2, 10, 10);
    }

    @Override
    public List<Habilidade> habilidadesRaciais() {
        return Collections.emptyList();
    }

    @Override
    public String toString() {
        return getNome();
    }

}
