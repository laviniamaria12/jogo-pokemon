package edu.pucgoias.pokemon;

public class ItemCura extends Item {
    private int quantidadeCura;

    public ItemCura(String nome, String efeito, int quantidadeCura) {
        super(nome, efeito);
        this.quantidadeCura = quantidadeCura;
    }

    
    public void aplicar(Pokemon p) {
        p.setVida(p.getVida() + quantidadeCura);
        System.out.println(p.getNome() + " foi curado em " + quantidadeCura + " pontos de vida.");
    }
}
