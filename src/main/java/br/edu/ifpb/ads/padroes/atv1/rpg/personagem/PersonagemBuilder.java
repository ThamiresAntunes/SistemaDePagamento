package br.edu.ifpb.ads.padroes.atv1.rpg.personagem;

import br.edu.ifpb.ads.padroes.atv1.rpg.classe.Classe;
import br.edu.ifpb.ads.padroes.atv1.rpg.equipamentos.arma.Arma;
import br.edu.ifpb.ads.padroes.atv1.rpg.equipamentos.armadura.Armadura;
import br.edu.ifpb.ads.padroes.atv1.rpg.habilidades.Habilidade;
import br.edu.ifpb.ads.padroes.atv1.rpg.raca.Raca;

import java.util.List;

public class PersonagemBuilder {

    private String nome;
    private Raca raca;
    private Classe classe;
    private Atributos atributos;
    private Arma arma;
    private Armadura armadura;
    private List<Habilidade> habilidades;

    public PersonagemBuilder comNome(String nome) {
        this.nome = nome;
        return this;
    }

    public PersonagemBuilder comRaca(Raca raca) {
        this.raca = raca;
        return this;
    }

    public PersonagemBuilder comClasse(Classe classe) {
        this.classe = classe;
        return this;
    }

    public PersonagemBuilder comAtributos(Atributos atributos) {
        this.atributos = atributos;
        return this;
    }

    public PersonagemBuilder comArma(Arma arma) {
        this.arma = arma;
        return this;
    }

    public PersonagemBuilder comArmadura(Armadura armadura) {
        this.armadura = armadura;
        return this;
    }

    public PersonagemBuilder comHabilidades(List<Habilidade> habilidades) {
        this.habilidades = habilidades;
        return this;
    }

    public Personagem build() {
        return new Personagem(
                nome, raca, classe,
                atributos, arma, armadura, habilidades
        );
    }
}
