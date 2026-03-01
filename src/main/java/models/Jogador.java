package models;

import java.util.ArrayList;
import java.util.List;

public class Jogador {
    private ArrayList<Card> cartas;
    private final String nome;
    private int pontuacao;

    public Jogador(String nome) {
        this.nome = nome;
        this.pontuacao = 0;
    }

    public int getPontuacao() {
        return pontuacao;
    }

    public List<Card> getCartas() {
        return cartas;
    }

    public Card jogaCarta(int index) {
        if (index < 0 || index >= cartas.size()) {
            throw new IllegalArgumentException("Índice de carta inválido.");
        }
        Card carta = cartas.get(index);

        cartas.remove(carta);

        return carta;
    }

    public String getNome() {
        return nome;
    }

    public void setCartas(ArrayList<Card> cartas) {
        if (cartas.size() > 3) {
            throw new IllegalArgumentException("O jogador só pode ter no máximo 3 cartas.");
        }

        this.cartas = cartas;
    }

    public void somaPonto() {
        this.pontuacao++;
    }
}
