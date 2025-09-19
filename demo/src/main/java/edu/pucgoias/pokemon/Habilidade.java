package edu.pucgoias.pokemon;

public class Habilidade {
    private String nome;
    private int poder;
    private String tipo;

    public Habilidade(String nome, int poder, String tipo) {
        this.nome = nome;
        this.poder = poder;
        this.tipo = tipo;
    }

    public void usar(Pokemon p) {
        p.receberDano(poder);
        System.out.println("Habilidade " + nome + " usada contra " + p.getNome());
    }
}
