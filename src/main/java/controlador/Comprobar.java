package controlador;

import modelo.beans.Mano;

import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.io.ObjectInputStream;
import java.util.LinkedList;

public class Comprobar {

    /*
    public void mostrarManos(){
        LinkedList<Mano> manos;
        manos = new Comprobar().mostrarManos();

        for (Mano mano : manos){
            mano.info();
        }
    }

    public LinkedList<Mano> sacarManos()throws IOException {
        LinkedList<Mano> manos;
        File manosArch= new File("manos.ser");

        try(ObjectInputStream ois = new ObjectInputStream(new FileInputStream(manosArch))){
            manos=(LinkedList<Mano>) ois.readObject();
        } catch (ClassNotFoundException e) {
            throw new RuntimeException(e);
        }
        return manos;
    }

     */
}
