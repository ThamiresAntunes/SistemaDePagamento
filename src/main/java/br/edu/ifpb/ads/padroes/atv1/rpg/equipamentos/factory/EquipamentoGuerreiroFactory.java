package br.edu.ifpb.ads.padroes.atv1.rpg.equipamentos.factory;

import br.edu.ifpb.ads.padroes.atv1.rpg.equipamentos.arma.Arma;
import br.edu.ifpb.ads.padroes.atv1.rpg.equipamentos.arma.Espada;
import br.edu.ifpb.ads.padroes.atv1.rpg.equipamentos.armadura.Armadura;
import br.edu.ifpb.ads.padroes.atv1.rpg.equipamentos.armadura.ArmaduraPesada;

public class EquipamentoGuerreiroFactory implements EquipamentoFactory{

    @Override
    public Arma criarArma() {
        return new Espada();
    }

    @Override
    public Armadura criarArmadura() {
        return new ArmaduraPesada();
    }
}
