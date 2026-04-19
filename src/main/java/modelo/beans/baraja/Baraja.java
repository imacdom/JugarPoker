package modelo.beans.baraja;

import modelo.beans.cartapoker.CartaPoker;
import modelo.beans.cartapoker.Palos;
import modelo.beans.cartapoker.ValorFigura;

import java.util.ArrayList;
import java.util.Collections;
import java.util.HashSet;

public class Baraja {

    private final HashSet<CartaPoker> baraja;

    public Baraja(){
        baraja = new HashSet<>();
        rellenarBaraja();
    }

    private void rellenarBaraja() {
        ArrayList<CartaPoker>listaCartas= new ArrayList<>();

        for (Palos palo:Palos.values()) {

            for (int i= 2; i <= 10; i++) {
                listaCartas.add(new CartaPoker(palo, i));
            }

            listaCartas.add(new CartaPoker(palo, ValorFigura.JACK.getValor()));
            listaCartas.add(new CartaPoker(palo, ValorFigura.REINA.getValor()));
            listaCartas.add(new CartaPoker(palo, ValorFigura.REY.getValor()));
            listaCartas.add(new CartaPoker(palo, ValorFigura.AS.getValor()));
        }
        Collections.shuffle(listaCartas);
        baraja.addAll(listaCartas);
    }

   public boolean barajaVacia(){
        if(baraja.isEmpty()){
            throw new BarajaVaciaExcepcion("Baraja vacía");
        }else{
            return false;
        }
   }


    public ArrayList<CartaPoker> cogerMano(){
        ArrayList<CartaPoker>mano= new ArrayList<>();
        CartaPoker carta;

        for (int i = 0; i < 5 && !barajaVacia() ; i++) {

            carta =baraja.iterator().next();
            mano.add(carta);
            baraja.remove(carta);
        }

        return mano;
    }

    public int size(){
        return baraja.size();
    }
}
