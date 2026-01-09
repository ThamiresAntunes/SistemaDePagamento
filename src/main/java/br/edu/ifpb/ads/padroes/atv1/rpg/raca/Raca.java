package br.edu.ifpb.ads.padroes.atv1.rpg.raca;

import br.edu.ifpb.ads.padroes.atv1.rpg.habilidades.Habilidade;
import br.edu.ifpb.ads.padroes.atv1.rpg.personagem.Atributos;

import java.util.List;

public interface Raca {
    String getNome();
    Atributos bonusInicial();
    List<Habilidade> habilidadesRaciais();
}
