package br.edu.ifpb.ads.padroes.atv1.rpg.personagem;

import br.edu.ifpb.ads.padroes.atv1.rpg.classe.Classe;
import br.edu.ifpb.ads.padroes.atv1.rpg.equipamentos.arma.Arma;
import br.edu.ifpb.ads.padroes.atv1.rpg.equipamentos.armadura.Armadura;
import br.edu.ifpb.ads.padroes.atv1.rpg.equipamentos.factory.EquipamentoFactory;
import br.edu.ifpb.ads.padroes.atv1.rpg.equipamentos.factory.EquipamentoFactoryProvider;
import br.edu.ifpb.ads.padroes.atv1.rpg.habilidades.Habilidade;
import br.edu.ifpb.ads.padroes.atv1.rpg.raca.Raca;

import java.util.ArrayList;
import java.util.List;

public class CriadorPersonagem {

    public Personagem criar(String nome, Raca raca, Classe classe) {

        //atributos
        Atributos base = classe.atributosBase();
        Atributos bonus = raca.bonusInicial();
        Atributos finais = base.somar(bonus);

        //equipamentos
        EquipamentoFactory equipamentoFactory =
                EquipamentoFactoryProvider.get(classe);

        Arma arma = equipamentoFactory.criarArma();
        Armadura armadura = equipamentoFactory.criarArmadura();

        //habilidades
        List<Habilidade> habilidades = new ArrayList<>();
        habilidades.addAll(classe.habilidadesBase());
        habilidades.addAll(raca.habilidadesRaciais());

        //o Builder
        return new PersonagemBuilder()
                .comNome(nome)
                .comRaca(raca)
                .comClasse(classe)
                .comAtributos(finais)
                .comArma(arma)
                .comArmadura(armadura)
                .comHabilidades(habilidades)
                .build();
    }
}
