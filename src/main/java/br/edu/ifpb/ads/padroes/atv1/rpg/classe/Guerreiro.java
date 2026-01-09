package br.edu.ifpb.ads.padroes.atv1.rpg.classe;

import br.edu.ifpb.ads.padroes.atv1.rpg.habilidades.Habilidade;
import br.edu.ifpb.ads.padroes.atv1.rpg.habilidades.HabilidadeRegistry;
import br.edu.ifpb.ads.padroes.atv1.rpg.personagem.Atributos;

import java.util.List;

public class Guerreiro implements Classe {

    @Override
    public Atributos atributosBase() {
        return new Atributos(15, 10, 8, 120, 30);
    }

    @Override
    public List<Habilidade> habilidadesBase() {
        return List.of(
                HabilidadeRegistry.get("GOLPE_DUPLO"),
                HabilidadeRegistry.get("BLOQUEIO")
        );
    }

    @Override
    public String getNome() {
        return "Guerreiro";
    }

    @Override
    public String toString() {
        return getNome();
    }
}
