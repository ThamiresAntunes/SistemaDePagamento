package br.edu.ifpb.ads.padroes.atv1.rpg;

import br.edu.ifpb.ads.padroes.atv1.rpg.classe.*;
import br.edu.ifpb.ads.padroes.atv1.rpg.personagem.*;
import br.edu.ifpb.ads.padroes.atv1.rpg.raca.*;

public class Main {

    public static void main(String[] args) {

        System.out.println("=== Criação de Personagem RPG ===");
        //Escolhas do jogador
        Raca raca = new Elfo();
        Classe classe = new Mago();

        //Criador (usa Builder, é usado para criar outros personagens)
        CriadorPersonagem criador = new CriadorPersonagem();

        Personagem personagem = criador.criar("Elandor", raca, classe);

        System.out.println(personagem);

        //listagem dos abributos do personagem manual
        System.out.println("Atributos finais:");
        System.out.println("Força: " + personagem.getAtributos().getForca());
        System.out.println("Inteligência: " + personagem.getAtributos().getInteligencia());
        System.out.println("Vida: " + personagem.getAtributos().getVida());
        System.out.println("Mana: " + personagem.getAtributos().getMana());

        System.out.println("Habilidades:");
        personagem.getHabilidades().forEach(h ->
                System.out.println("- " + h.getNome())
        );

        System.out.println("Equipamentos:");
        System.out.println("Arma: " + personagem.getArma().getNome());
        System.out.println("Armadura: " + personagem.getArmadura().getNome());

        Raca raca2 = new Orc();
        Classe classe2 = new Arqueiro();
        Personagem personagem2 = criador.criar("ArquiOrc", raca2, classe2);
        System.out.println("\n" + personagem2);
        System.out.println(personagem2.getArma().getNome());

    }
}
