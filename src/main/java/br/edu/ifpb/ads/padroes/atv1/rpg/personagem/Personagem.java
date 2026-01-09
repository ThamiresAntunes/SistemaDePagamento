package br.edu.ifpb.ads.padroes.atv1.rpg.personagem;

import br.edu.ifpb.ads.padroes.atv1.rpg.classe.Classe;
import br.edu.ifpb.ads.padroes.atv1.rpg.equipamentos.arma.Arma;
import br.edu.ifpb.ads.padroes.atv1.rpg.equipamentos.armadura.Armadura;
import br.edu.ifpb.ads.padroes.atv1.rpg.habilidades.Habilidade;
import br.edu.ifpb.ads.padroes.atv1.rpg.raca.Raca;

import java.util.List;

public class Personagem {

    private String nome;
    private Raca raca;
    private Classe classe;
    private Atributos atributos;
    private Arma arma;
    private Armadura armadura;
    private List<Habilidade> habilidades;

    public Personagem(String nome, Raca raca, Classe classe, Atributos atributos, Arma arma, Armadura armadura, List<Habilidade> habilidades) {
        this.nome = nome;
        this.raca = raca;
        this.classe = classe;
        this.atributos = atributos;
        this.arma = arma;
        this.armadura = armadura;
        this.habilidades = habilidades;
    }

    // Getters
    public String getNome() {
        return nome;
    }

    public Raca getRaca() {
        return raca;
    }

    public Classe getClasse() {
        return classe;
    }

    public Atributos getAtributos() {
        return atributos;
    }

    public Arma getArma() {
        return arma;
    }

    public Armadura getArmadura() {
        return armadura;
    }

    public List<Habilidade> getHabilidades() {
        return habilidades;
    }

    @Override
    public String toString() {
        return String.format(
                """
                Personagem:
                Nome: %s
                Raça: %s
                Classe: %s
                Atributos: %s
                Arma: %s
                Armadura: %s
                Habilidades: %s
                """,
                nome,
                raca,
                getClasse().getNome(),
                atributos,
                arma,
                armadura,
                habilidades
        );
    }

}
