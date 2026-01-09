package br.edu.ifpb.ads.padroes.atv1.rpg.classe;

import br.edu.ifpb.ads.padroes.atv1.rpg.habilidades.Habilidade;
import br.edu.ifpb.ads.padroes.atv1.rpg.habilidades.HabilidadeRegistry;
import br.edu.ifpb.ads.padroes.atv1.rpg.personagem.Atributos;

import java.util.List;

public class Arqueiro implements Classe {

    @Override
    public Atributos atributosBase() {
        return new Atributos(10, 18,8,100,40);
    }

    @Override
    public List<Habilidade> habilidadesBase() {
        return List.of(
                HabilidadeRegistry.get("TIRO_PRECISO"),
                HabilidadeRegistry.get("CHUVA_DE_FLECHAS")
        );
    }

    @Override
    public String getNome() {
        return "Arqueiro";
    }

    @Override
    public String toString() {
        return getNome();
    }

}
