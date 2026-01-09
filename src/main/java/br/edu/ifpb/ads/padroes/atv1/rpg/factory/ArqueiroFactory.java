package br.edu.ifpb.ads.padroes.atv1.rpg.factory;

import br.edu.ifpb.ads.padroes.atv1.rpg.classe.Arqueiro;
import br.edu.ifpb.ads.padroes.atv1.rpg.classe.Classe;

public class ArqueiroFactory implements ClasseFactory {
    @Override
    public Classe criarClasse() {
        return new Arqueiro();
    }
}
