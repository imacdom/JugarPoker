package modelo.procesos;

import modelo.beans.Mano;
import modelo.beans.cartapoker.CartaPoker;

import java.io.*;
import java.util.ArrayList;
import java.util.LinkedList;

public class JuegoPokerImpl implements  JuegoPoker {


    //[2,2,6,6,6]
    @Override
    public boolean isFull(ArrayList<CartaPoker> cartasJugador) {
        ArrayList<CartaPoker> cartas = new ArrayList<>(cartasJugador);
        CartaPoker cartaActual;
        CartaPoker cartaComparativa;
        int numCartasRep = 0;
        boolean tresIguales = false;
        boolean dosIguales = false;

        for (int i = 0; i < cartas.size(); i++) {
            cartaActual = cartas.get(i);

            if (!tresIguales || !dosIguales) {
                for (int j = i + 1; j < cartas.size(); j++) {
                    cartaComparativa = cartas.get(j);

                    if (cartaActual.getValor() == cartaComparativa.getValor()) {
                        numCartasRep++;
                        cartas.remove(cartaComparativa);
                        j--;
                    }
                }
            }

            if(i==0 && numCartasRep==0){
                return false;
            }

            if (numCartasRep == 2) {
                tresIguales = true;
            } else if (numCartasRep == 1) {
                dosIguales = true;
            }

            numCartasRep = 0;
        }

        return tresIguales && dosIguales;
    }

    //[Q,3,3,3,3]
    @Override
    public boolean isPoker(ArrayList<CartaPoker> listaCarta) {
        ArrayList<CartaPoker> cartas = new ArrayList<>(listaCarta);
        CartaPoker cartaActual;
        CartaPoker cartaComparativa;
        int cartasRep = 0;

        for (int i = 0; i < cartas.size(); i++) {
            cartaActual = cartas.get(i);

            for (int j = i + 1; j < cartas.size(); j++) {
                cartaComparativa = cartas.get(j);

                if (cartaActual.getValor() == cartaComparativa.getValor()) {
                    cartasRep++;
                    cartas.remove(cartaComparativa);
                    j--;
                }
            }
            if (cartasRep <3 && cartasRep !=0 ) {
                return false;
            }
        }

        return cartasRep==3;
    }


    //[3,3,K,K,5]
    @Override
    public boolean isDoblePareja(ArrayList<CartaPoker> listaCarta) {
        ArrayList<CartaPoker> cartas = new ArrayList<>(listaCarta);
        CartaPoker cartaActual;
        CartaPoker cartaComparativa;
        int cartasRep=0;
        int numParejas=0;

        for (int i = 0; i < cartas.size(); i++) {
            cartaActual= cartas.get(i);

            for (int j = i+1; j < cartas.size(); j++) {
                cartaComparativa= cartas.get(j);

                if(cartaActual.getValor()==cartaComparativa.getValor()){
                    cartasRep++;
                    cartas.remove(cartaComparativa);
                    j--;
                }
            }

            if(cartasRep==1){
                numParejas++;
            } else if (cartasRep>1) {
                return false;
            }
            cartasRep=0;
        }
        return numParejas==2;
    }

}