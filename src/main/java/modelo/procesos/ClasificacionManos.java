package modelo.procesos;

import modelo.beans.Mano;

import java.io.*;
import java.util.ArrayList;
import java.util.LinkedList;

public class ClasificacionManos {
    private final JuegoPokerImpl juegoPoker;

    public ClasificacionManos(){
        this.juegoPoker= new JuegoPokerImpl();
    }

    public void leerArchivoManos(String nombreArch) throws IOException, ManoIncorrectaExcepcion {
        File archManos = new File(nombreArch);
        LinkedList<Mano> manos;

        if (!archManos.exists() && !archManos.canRead()) {
            throw new IOException("No se pudo leer el archivo");
        }

        try (ObjectInputStream ois = new ObjectInputStream(new FileInputStream(archManos))) {

            manos = (LinkedList<Mano>) ois.readObject();

        } catch (ClassNotFoundException e) {
            throw new RuntimeException("No se pudo leer el objeto");
        }

        comprobarManos(manos);
    }

    private void comprobarManos(LinkedList<Mano> manosJugadores) throws ManoIncorrectaExcepcion, IOException {

        ArrayList<Mano> manosIsFull = new ArrayList<>();
        ArrayList<Mano> manosIsPoker = new ArrayList<>();
        ArrayList<Mano> manosIsDoblePareja = new ArrayList<>();


        for (Mano mano : manosJugadores) {

            if (mano.getCartas().size() != 5) {
                throw new ManoIncorrectaExcepcion("La mano no tiene 5 cartas");
            }

            if (juegoPoker.isFull(mano.getCartas())) {
                manosIsFull.add(mano);

            } else if (juegoPoker.isPoker(mano.getCartas())) {
                manosIsPoker.add(mano);

            } else if (juegoPoker.isDoblePareja(mano.getCartas())) {
                manosIsDoblePareja.add(mano);
            }
        }

        guardarNombres(manosIsFull, "full.txt");
        guardarNombres(manosIsPoker, "poker.txt");
        guardarNombres(manosIsDoblePareja, "doblePareja.txt");
    }



    private void guardarNombres(ArrayList<Mano> listaManos, String nombreArchivo) throws IOException{
        File arch = new File(nombreArchivo);
        try(PrintWriter pw = new PrintWriter(new FileWriter(arch,true))){

            for (Mano mano : listaManos) {
                pw.print(mano.getId_Jugador()+" ");
            }
            if(!listaManos.isEmpty()) {
                pw.println();
            }

        }catch (IOException e){
            throw new IOException("Error al guardar nombres");
        }
    }



}
