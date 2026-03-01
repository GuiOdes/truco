package models;

import enums.Naipe;
import enums.Numero;
import enums.Resultado;

public class Card {
    private final Naipe naipe;
    private final Numero numero;
    private final boolean isManilha;

    public Card(Naipe naipe, Numero numero) {
        this.naipe = naipe;
        this.numero = numero;
        this.isManilha = isManilha(naipe, numero);
    }

    public Naipe getNaipe() {
        return naipe;
    }

    public Numero getNumero() {
        return numero;
    }

    public boolean isManilha() {
        return isManilha;
    }

    public Resultado ganhaDe(Card otherCard) {
        if (this.isManilha() && !otherCard.isManilha()) {
            return Resultado.GANHA;
        }

        if (!this.isManilha() && otherCard.isManilha()) {
            return Resultado.PERDE;
        }

        if (this.isManilha && otherCard.isManilha()) {
            return this.naipe.getValor() > otherCard.naipe.getValor() ? Resultado.GANHA : Resultado.PERDE;
        }

        if (this.numero.getValor() == otherCard.numero.getValor()) {
            return Resultado.EMPATA;
        }

        return this.numero.getValor() > otherCard.numero.getValor() ? Resultado.GANHA : Resultado.PERDE;
    }

    private boolean isManilha(Naipe naipe, Numero numero) {
        return naipe == Naipe.OUROS && numero == Numero.SETE
            || naipe == Naipe.ESPADAS && numero == Numero.AS
            || naipe == Naipe.COPAS && numero == Numero.SETE
            || naipe == Naipe.PAUS && numero == Numero.QUATRO;
    }

    @Override
    public String toString() {
        return String.format("%s de %s", numero.name(), naipe.name());
    }
}
