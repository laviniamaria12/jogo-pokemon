package edu.pucgoias.pokemon;

public class Main {
    public static void main(String[] args) {
    
        Pokemon pikachu = new Pokemon("Pikachu", "Elétrico", 5, 100);
        Pokemon charmander = new Pokemon("Charmander", "Fogo", 5, 100);

        Habilidade choque = new Habilidade("Choque do Trovão", 20, "Elétrico");
        Habilidade brasa = new Habilidade("Brasa", 15, "Fogo");

        Treinador ash = new Treinador("Ash", 15);
        Treinador brock = new Treinador("Brock", 17);

        ash.capturarPokemon(pikachu);
        brock.capturarPokemon(charmander);

        choque.usar(charmander);
        brasa.usar(pikachu);

        ItemCura pocao = new ItemCura("Poção", "Cura", 30);
        pocao.aplicar(pikachu);

        ItemEvolucao pedra = new ItemEvolucao("Pedra do Trovão", "Evolução");
        pedra.aplicar(pikachu);

        Batalha batalha = new Batalha(ash, brock);
        batalha.iniciar();
        batalha.registrarTurno();
    }
}
