package br.edu.ifpb.ads.padroes.atv1.rpg.habilidades;

// Cloneable indica que os objetos dessa interface podem ser clonados
public interface Habilidade extends Cloneable{
    String getNome();
    void executar();
    Habilidade clone(); // metodo para clonar a habilidade (Prototype)
}
