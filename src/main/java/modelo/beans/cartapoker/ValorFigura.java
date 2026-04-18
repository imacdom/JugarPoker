package modelo.beans.cartapoker;

public enum ValorFigura {

    JACK(11),
    REINA(12),
    REY(13),
    AS(14);

    private final int valor;

    ValorFigura(int valor){
        this.valor = valor;
    }

    public int getValor() {
        return valor;
    }
}
