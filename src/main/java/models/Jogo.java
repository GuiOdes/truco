package models;

import enums.Resultado;

public class Jogo {
    private final Baralho baralho;
    private final Jogador jogador1;
    private final Jogador jogador2;

    public Jogo(String nomeJogador1, String nomeJogador2) {
        this.baralho = new Baralho();
        this.jogador1 = new Jogador(nomeJogador1);
        this.jogador2 = new Jogador(nomeJogador2);
    }

    public Baralho getBaralho() {
        return baralho;
    }

    public Jogador getJogador1() {
        return jogador1;
    }

    public Jogador getJogador2() {
        return jogador2;
    }

    public void combate(Card cartaJogador1, Card cartaJogador2) {
        switch (cartaJogador1.ganhaDe(cartaJogador2)) {
            case GANHA:
                jogador1.somaPonto();
                System.out.println(jogador1.getNome() + " ganha a rodada!");
                break;
            case PERDE:
                jogador2.somaPonto();
                System.out.println(jogador2.getNome() + " ganha a rodada!");
                break;
            case EMPATA:
                System.out.println("Empate! Ninguém ganha a rodada.");
                break;
        }
    }
}
