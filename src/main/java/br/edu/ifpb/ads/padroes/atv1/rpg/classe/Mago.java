package br.edu.ifpb.ads.padroes.atv1.rpg.classe;

import br.edu.ifpb.ads.padroes.atv1.rpg.habilidades.Habilidade;
import br.edu.ifpb.ads.padroes.atv1.rpg.habilidades.HabilidadeRegistry;
import br.edu.ifpb.ads.padroes.atv1.rpg.personagem.Atributos;

import java.util.List;

public class Mago implements Classe {
    @Override
    public Atributos atributosBase() {
        return new Atributos(6, 8, 18, 80, 150);
    }

    @Override
    public List<Habilidade> habilidadesBase() {
        return List.of(
                HabilidadeRegistry.get("BOLA_DE_FOGO"),
                HabilidadeRegistry.get("CURA")
        );
    }

    @Override
    public String getNome() {
        return "Mago";
    }

    @Override
    public String toString() {
        return getNome();
    }
}
