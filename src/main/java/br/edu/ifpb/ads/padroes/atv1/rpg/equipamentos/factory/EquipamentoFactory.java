package br.edu.ifpb.ads.padroes.atv1.rpg.equipamentos.factory;

import br.edu.ifpb.ads.padroes.atv1.rpg.equipamentos.arma.Arma;
import br.edu.ifpb.ads.padroes.atv1.rpg.equipamentos.armadura.Armadura;

public interface EquipamentoFactory {
    Arma criarArma();
    Armadura criarArmadura();
}
