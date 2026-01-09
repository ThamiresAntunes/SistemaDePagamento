package br.edu.ifpb.ads.padroes.atv1.rpg.equipamentos.factory;

import br.edu.ifpb.ads.padroes.atv1.rpg.equipamentos.arma.Arma;
import br.edu.ifpb.ads.padroes.atv1.rpg.equipamentos.arma.Cajado;
import br.edu.ifpb.ads.padroes.atv1.rpg.equipamentos.armadura.Armadura;
import br.edu.ifpb.ads.padroes.atv1.rpg.equipamentos.armadura.ArmaduraLeve;
import br.edu.ifpb.ads.padroes.atv1.rpg.equipamentos.armadura.Tunica;

public class EquipamentoMagoFactory implements EquipamentoFactory{

    @Override
    public Arma criarArma() {
        return new Cajado();
    }

    @Override
    public Armadura criarArmadura() {
        return new Tunica();
    }
}
