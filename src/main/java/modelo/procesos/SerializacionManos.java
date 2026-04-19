package modelo.procesos;

import modelo.beans.baraja.Baraja;
import modelo.beans.Mano;
import modelo.beans.cartapoker.CartaPoker;

import java.io.*;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashSet;
import java.util.LinkedList;

public class SerializacionManos{
    LinkedList<Mano> listaManos;
    Baraja baraja = new Baraja();


    public SerializacionManos() {
        listaManos= new LinkedList<>();
    }

    public void serializar()throws IOException {
        addManos();

        File manosArch= new File("manos.ser");

        try(ObjectOutputStream oos = new ObjectOutputStream(new FileOutputStream(manosArch))){

            if (listaManos.isEmpty()) {
                throw new RuntimeException("La lista de manos está vacía");
            }

            oos.writeObject(listaManos);

        } catch (IOException e) {
            throw new IOException("Error al serializar mano");
        }
    }


    private void addManos(){
        ArrayList<String> ids= idAleatorio();
        baraja= new Baraja();
        listaManos= new LinkedList<>();

        for (String id : ids) {
            listaManos.add(new Mano(id, baraja.cogerMano()));
        }
    }

    private ArrayList<String> idAleatorio(){
        ArrayList<String> ids = new ArrayList<>();
        ids.add("JuanJose01");
        ids.add("XxLoloxX");
        ids.add("GarcilasoV");
        ids.add("Z_judeath_Z");
        ids.add("Anastasio20");
        ids.add("MarveGK");
        ids.add("0192Amparo");
        ids.add("Zz_Vega_zZ");
        ids.add("P-Reverte22");
        ids.add("Rafa00");
        Collections.shuffle(ids);

        return ids;
    }

}
