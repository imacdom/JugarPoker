package modelo.beans.cartapoker;

import java.io.Serializable;

public class CartaPoker implements Serializable {
    private Palos palo;
    private int valor;


    public CartaPoker(Palos palo, int valor) {
        this.palo = palo;
        verificarValor(valor);
    }

    private void verificarValor(int valor){
        if(valor>1 && valor<15){
            this.valor=valor;
        }else{
            throw new IndexOutOfBoundsException("Carta fuera de valor");
        }
    }

    public Palos getPalo() {
        return palo;
    }

    public int getValor() {
        return valor;
    }

}
