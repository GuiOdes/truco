package models;

import enums.Naipe;
import enums.Numero;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;

public class Baralho {
    private final List<Card> cardSet = new ArrayList<>();

    public Baralho() {
        Arrays.stream(Naipe.values()).forEach(naipe -> {
            Arrays.stream(Numero.values()).forEach(numero -> {
                cardSet.add(new Card(naipe, numero));
            });
        });
    }

    public List<Card> getCardSet() {
        return cardSet;
    }

    public ArrayList<Card> retira3Cartas() {
        ArrayList<Card> cartasRetiradas = cardSet.stream().limit(3).collect(ArrayList::new, ArrayList::add, ArrayList::addAll);

        cardSet.removeAll(cartasRetiradas);

        return cartasRetiradas;
    }

    public void embaralhar() {
        Collections.shuffle(cardSet);
    }
}
