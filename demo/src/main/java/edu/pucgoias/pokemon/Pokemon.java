package edu.pucgoias.pokemon;

public class Pokemon {
    private String nome;
    private String tipo;
    private int nivel;
    private int vida;

    public Pokemon(String nome, String tipo, int nivel, int vida) {
        this.nome = nome;
        this.tipo = tipo;
        this.nivel = nivel;
        this.vida = vida;
    }

    public void atacar() {
        System.out.println(nome + " atacou!");
    }

    public void receberDano(int dano) {
        vida -= dano;
        System.out.println(nome + " recebeu " + dano + " de dano.");
    }

    public void evoluir() {
        nivel++;
        System.out.println(nome + " evoluiu para o nível " + nivel);
    }


    public int getVida() { return vida; }
    public void setVida(int vida) { this.vida = vida; }
    public String getNome() { return nome; }
}
