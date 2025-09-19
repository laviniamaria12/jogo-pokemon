package edu.pucgoias.pokemon;

import java.util.ArrayList;

public class Treinador {
    private String nome;
    private int idade;
    private ArrayList<Pokemon> pokemons = new ArrayList<>();

    public Treinador(String nome, int idade) {
        this.nome = nome;
        this.idade = idade;
    }

    public void capturarPokemon(Pokemon p) {
        pokemons.add(p);
        System.out.println(nome + " capturou " + p.getNome());
    }

    public void listarPokemons() {
        System.out.println("Pokémons de " + nome + ":");
        for (Pokemon p : pokemons) {
            System.out.println("- " + p.getNome());
        }
    }

    public ArrayList<Pokemon> getPokemons() {
        return pokemons;
    }
}
