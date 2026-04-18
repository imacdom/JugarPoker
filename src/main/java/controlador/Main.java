package controlador;

import modelo.beans.Mano;
import modelo.procesos.SerializacionManos;

import java.io.IOException;
import java.util.LinkedList;

public class Main {
    public static void main() throws IOException {

        // SerializacionManos serializacionManos= new SerializacionManos();
        // serializacionManos.serializar();


        Programa programa= new Programa();
        programa.ejecutar();

    }
}
