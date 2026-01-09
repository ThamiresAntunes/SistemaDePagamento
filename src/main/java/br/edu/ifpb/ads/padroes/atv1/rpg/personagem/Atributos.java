package br.edu.ifpb.ads.padroes.atv1.rpg.personagem;

public class Atributos {
    private int forca;
    private int agilidade;
    private int inteligencia;
    private int vida;
    private int mana;

    public Atributos(int forca, int agilidade, int inteligencia, int vida, int mana) {
        this.forca = forca;
        this.agilidade = agilidade;
        this.inteligencia = inteligencia;
        this.vida = vida;
        this.mana = mana;
    }

    public Atributos somar(Atributos bonus) {
        return new Atributos(
                this.forca + bonus.forca,
                this.agilidade + bonus.agilidade,
                this.inteligencia + bonus.inteligencia,
                this.vida + bonus.vida,
                this.mana + bonus.mana
        );
    }

    public int getForca() {
        return forca;
    }

    public int getAgilidade() {
        return agilidade;
    }

    public int getInteligencia() {
        return inteligencia;
    }

    public int getVida() {
        return vida;
    }

    public int getMana() {
        return mana;
    }

    @Override
    public String toString() {
        return String.format(
                "[Força=%d, Agilidade=%d, Inteligência=%d, Vida=%d, Mana=%d]",
                forca, agilidade, inteligencia, vida, mana
        );
    }

}
