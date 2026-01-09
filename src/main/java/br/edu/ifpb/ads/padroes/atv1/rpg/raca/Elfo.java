package br.edu.ifpb.ads.padroes.atv1.rpg.raca;

import br.edu.ifpb.ads.padroes.atv1.rpg.habilidades.Habilidade;
import br.edu.ifpb.ads.padroes.atv1.rpg.habilidades.HabilidadeRegistry;
import br.edu.ifpb.ads.padroes.atv1.rpg.personagem.Atributos;

import java.util.List;

public class Elfo implements Raca {

    @Override
    public String getNome() {
        return "Elfo";
    }

    @Override
    public Atributos bonusInicial() {
        return new Atributos(0, 4, 2, -10, 20);
    }

    @Override
    public List<Habilidade> habilidadesRaciais() {
        return List.of(
                HabilidadeRegistry.get("AGILIDADE_ELFICA")
        );
    }

    @Override
    public String toString() {
        return getNome();
    }

}
