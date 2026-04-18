package modelo.beans;

import modelo.beans.cartapoker.CartaPoker;

import java.io.Serializable;
import java.util.ArrayList;

public class Mano implements Serializable {
    private final String id_Jugador;
    private final ArrayList<CartaPoker> cartas;

    public Mano(String id_Jugador, ArrayList<CartaPoker> cartas) {
        this.id_Jugador = id_Jugador;
        this.cartas = cartas;
    }

    public String getId_Jugador() {
        return id_Jugador;
    }

    public ArrayList<CartaPoker> getCartas() {
        return cartas;
    }

}








/* MÉTODOS DE COMPROBACIÓN

    private void mostrarMano() {
        for (CartaPoker carta : cartas){
            System.out.print(carta.getValor());
            System.out.print(carta.getPalo());
        }
    }

    public void info() {
        System.out.println(id_Jugador);
        mostrarMano();
    }

*/

