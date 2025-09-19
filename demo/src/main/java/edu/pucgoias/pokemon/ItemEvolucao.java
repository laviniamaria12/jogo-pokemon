package edu.pucgoias.pokemon;

public class ItemEvolucao extends Item {
    public ItemEvolucao(String nome, String efeito) {
        super(nome, efeito);
    }

    @Override
    public void aplicar(Pokemon p) {
        p.evoluir();
        System.out.println("O item de evolução foi usado em " + p.getNome());
    }
}
