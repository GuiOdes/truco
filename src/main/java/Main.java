import models.Card;
import models.Jogo;

import java.util.Random;

public class Main {
    public static void main(String[] args) {
        Jogo jogo = new Jogo("Alice", "Bob");

        jogo.getBaralho().embaralhar();

        jogo.getJogador1().setCartas(jogo.getBaralho().retira3Cartas());
        jogo.getJogador2().setCartas(jogo.getBaralho().retira3Cartas());

        var random = new Random();

        while (jogo.getJogador1().getPontuacao() < 12 && jogo.getJogador2().getPontuacao() < 12) {
            if (jogo.getJogador1().getCartas().isEmpty()) {
                System.out.println("Reabastecendo as cartas para os jogadores...");
                jogo.getJogador1().setCartas(jogo.getBaralho().retira3Cartas());
                jogo.getJogador2().setCartas(jogo.getBaralho().retira3Cartas());
            }

            Card cartaJogador1 = jogo.getJogador1().jogaCarta(random.nextInt(jogo.getJogador1().getCartas().size()));
            Card cartaJogador2 = jogo.getJogador2().jogaCarta(random.nextInt(jogo.getJogador2().getCartas().size()));

            System.out.println(jogo.getJogador1().getNome() + " tem a carta: " + cartaJogador1);
            System.out.println(jogo.getJogador2().getNome() + " tem a carta: " + cartaJogador2);

            jogo.combate(cartaJogador1, cartaJogador2);

            System.out.println("Pontuação geral:");
            System.out.println(jogo.getJogador1().getNome() + ": " + jogo.getJogador1().getPontuacao());
            System.out.println(jogo.getJogador2().getNome() + ": " + jogo.getJogador2().getPontuacao());
        }
    }
}
