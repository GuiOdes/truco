package enums;

public enum Naipe {
    OUROS(1), ESPADAS(2), COPAS(3), PAUS(4);

    private final int valor;

    Naipe(int valor) {
        this.valor = valor;
    }

    public int getValor() {
        return valor;
    }
}
