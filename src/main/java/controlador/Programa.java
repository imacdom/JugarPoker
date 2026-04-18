package controlador;

import modelo.beans.Mano;
import modelo.procesos.JuegoPokerImpl;
import vista.UtilidadesES;

import java.io.File;
import java.util.LinkedList;

public class Programa {

    public void ejecutar(){
        JuegoPokerImpl juegoPoker= new JuegoPokerImpl();
        UtilidadesES utilES = new UtilidadesES();
        String nombreArch;
        File archManos;
        LinkedList<Mano> manosJugadores;

        try {
            nombreArch=utilES.pedirCadena("Introduce el nombre del archivo que desea leer: ");
            archManos= new File(nombreArch);
            manosJugadores=juegoPoker.leerArchivoManos(archManos);
            juegoPoker.comprobarManos(manosJugadores);

        }catch (Exception e){
            System.out.println(e.getMessage());
        }




    }

}
