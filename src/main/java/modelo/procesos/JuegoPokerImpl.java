package modelo.procesos;

import modelo.beans.Mano;
import modelo.beans.cartapoker.CartaPoker;

import java.io.*;
import java.util.ArrayList;
import java.util.LinkedList;

public class JuegoPokerImpl implements  JuegoPoker {

    public LinkedList<Mano> leerArchivoManos(File archManos) throws IOException {
        LinkedList<Mano> manos;

        if (!archManos.exists() && !archManos.canRead()) {
            throw new IOException("No se pudo leer el archivo");
        }

        try (ObjectInputStream ois = new ObjectInputStream(new FileInputStream(archManos))) {

            manos = (LinkedList<Mano>) ois.readObject();

        } catch (ClassNotFoundException e) {
            throw new RuntimeException("No se pudo leer el objeto");
        }

        return manos;
    }

    public void comprobarManos(LinkedList<Mano> manosJugadores) throws ManoIncorrectaExcepcion, IOException {

        ArrayList<Mano> manosIsFull = new ArrayList<>();
        ArrayList<Mano> manosIsPoker = new ArrayList<>();
        ArrayList<Mano> manosIsDoblePareja = new ArrayList<>();


        for (Mano mano : manosJugadores) {

            if (mano.getCartas().size() != 5) {
                throw new ManoIncorrectaExcepcion("La mano no tiene 5 cartas");
            }

            if (isFull(mano.getCartas())) {
                manosIsFull.add(mano);

            } else if (isPoker(mano.getCartas())) {
                manosIsPoker.add(mano);

            } else if (isDoblePareja(mano.getCartas())) {
                manosIsDoblePareja.add(mano);
            }
        }

        guardarNombres(manosIsFull, "full.txt");
        guardarNombres(manosIsPoker, "poker.txt");
        guardarNombres(manosIsDoblePareja, "doblePareja.txt");
    }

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

    private void guardarNombres(ArrayList<Mano> listaManos, String nombreArchivo) throws IOException{
        File arch = new File(nombreArchivo);
        try(PrintWriter pw = new PrintWriter(new FileWriter(arch))){

                for (Mano mano : listaManos) {
                    pw.print(mano.getId_Jugador()+"/");
                }

        }catch (IOException e){
            throw new IOException("Error al guardar nombres");
        }
    }

}