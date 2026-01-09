package br.edu.ifpb.ads.padroes.atv1.rpg.equipamentos.factory;

import br.edu.ifpb.ads.padroes.atv1.rpg.equipamentos.arma.Arco;
import br.edu.ifpb.ads.padroes.atv1.rpg.equipamentos.arma.Arma;
import br.edu.ifpb.ads.padroes.atv1.rpg.equipamentos.armadura.Armadura;
import br.edu.ifpb.ads.padroes.atv1.rpg.equipamentos.armadura.ArmaduraLeve;

public class EquipamentoArqueiroFactory implements EquipamentoFactory{

    @Override
    public Arma criarArma() {
        return new Arco();
    }

    @Override
    public Armadura criarArmadura() {
        return new ArmaduraLeve();
    }
}
