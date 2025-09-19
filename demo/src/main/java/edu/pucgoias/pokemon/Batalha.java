package edu.pucgoias.pokemon;

public class Batalha {
    private Treinador treinador1;
    private Treinador treinador2;

    public Batalha(Treinador t1, Treinador t2) {
        this.treinador1 = t1;
        this.treinador2 = t2;
    }

    public void iniciar() {
        System.out.println("Batalha iniciada entre " + treinador1.getPokemons().get(0).getNome()
                + " e " + treinador2.getPokemons().get(0).getNome());
    }

    public void registrarTurno() {
        System.out.println("Um turno foi registrado");
    }
}
