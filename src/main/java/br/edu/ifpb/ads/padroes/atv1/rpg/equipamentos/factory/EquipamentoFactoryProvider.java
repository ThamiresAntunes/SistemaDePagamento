package br.edu.ifpb.ads.padroes.atv1.rpg.equipamentos.factory;

import br.edu.ifpb.ads.padroes.atv1.rpg.classe.Arqueiro;
import br.edu.ifpb.ads.padroes.atv1.rpg.classe.Classe;
import br.edu.ifpb.ads.padroes.atv1.rpg.classe.Guerreiro;
import br.edu.ifpb.ads.padroes.atv1.rpg.classe.Mago;

public class EquipamentoFactoryProvider {

    private EquipamentoFactoryProvider() {
        // impede instanciação
    }

    public static EquipamentoFactory get(Classe classe) {

        if (classe instanceof Guerreiro) {
            return new EquipamentoGuerreiroFactory();
        }

        if (classe instanceof Mago) {
            return new EquipamentoMagoFactory();
        }

        if (classe instanceof Arqueiro) {
            return new EquipamentoArqueiroFactory();
        }

        throw new IllegalArgumentException(
                "Classe não suportada: " + classe.getNome()
        );
    }
}