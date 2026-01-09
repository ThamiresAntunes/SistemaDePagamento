package br.edu.ifpb.ads.padroes.atv1.rpg.factory;

import br.edu.ifpb.ads.padroes.atv1.rpg.classe.Classe;
import br.edu.ifpb.ads.padroes.atv1.rpg.classe.Guerreiro;

public class GuerreiroFactory implements ClasseFactory {
    @Override
    public Classe criarClasse() {
        return new Guerreiro();
    }
}
