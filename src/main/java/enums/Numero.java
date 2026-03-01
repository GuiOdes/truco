package enums;

public enum Numero {
    QUATRO(1),
    CINCO(2),
    SEIS(3),
    SETE(4),
    DAMA(5),
    VALETE(6),
    REI(7),
    AS(8),
    DOIS(9),
    TRES(10);

    private final int valor;

    Numero(int valor) {
        this.valor = valor;
    }

    public int getValor() {
        return valor;
    }
}
