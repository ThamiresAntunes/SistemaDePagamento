package br.edu.ifpb.ads.padroes.atv1.rpg.habilidades;

import java.util.HashMap;
import java.util.Map;

//guarda modelos prontos (protótipos) de habilidades e devolve cópias (clones) quando é pedido
public class HabilidadeRegistry {
    private static Map<String, Habilidade> habilidades = new HashMap<>();

    private HabilidadeRegistry() {}

    static {
        habilidades.put("GOLPE_DUPLO", new GolpeDuplo());
        habilidades.put("BOLA_DE_FOGO", new BolaDeFogo());
        habilidades.put("TIRO_PRECISO", new TiroPreciso());
        habilidades.put("AGILIDADE_ELFICA", new AgilidadeElfica());
        habilidades.put("FURIA_ORC", new FuriaOrc());
        habilidades.put("CHUVA_DE_FLECHAS", new ChuvaDeFlechas());
        habilidades.put("CURA", new Cura());
        habilidades.put("BLOQUEIO", new Bloqueio());
    }

    public static Habilidade get(String chave) {
        Habilidade habilidade = habilidades.get(chave);
        if (habilidade == null) {
            throw new IllegalArgumentException("Habilidade não registrada: " + chave);
        }
        return habilidade.clone();
    }
}