package br.edu.ifpb.ads.padroes.atv1.rpg.classe;

import br.edu.ifpb.ads.padroes.atv1.rpg.habilidades.Habilidade;
import br.edu.ifpb.ads.padroes.atv1.rpg.personagem.Atributos;

import java.util.List;

public interface Classe {

    Atributos atributosBase();

    List<Habilidade> habilidadesBase();

    String getNome();
}