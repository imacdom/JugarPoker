package modelo.procesos;

import modelo.beans.cartapoker.CartaPoker;

import java.util.ArrayList;

public interface JuegoPoker {
    public boolean isFull(ArrayList<CartaPoker> listaCarta);
    public boolean isPoker(ArrayList<CartaPoker> listaCarta);
    public boolean isDoblePareja(ArrayList<CartaPoker> listaCarta);
}
