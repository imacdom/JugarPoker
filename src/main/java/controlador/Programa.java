package controlador;

import modelo.beans.Mano;
import modelo.procesos.ClasificacionManos;
import modelo.procesos.JuegoPokerImpl;
import modelo.procesos.SerializacionManos;
import vista.UtilidadesES;

import java.io.File;
import java.util.LinkedList;

public class Programa {
    UtilidadesES utilES;
    SerializacionManos serializacionManos;
    ClasificacionManos clasificacionManos;

    public void ejecutar(){
       utilES= new UtilidadesES();
       serializacionManos= new SerializacionManos();
       clasificacionManos = new ClasificacionManos();
       String nombreArch;
       int respuesta;

       try{

           do{
               serializacionManos.serializar();
               nombreArch= utilES.pedirCadena("Introduce el nombre del archivo donde se encuentran las manos: ");
               clasificacionManos.leerArchivoManos(nombreArch);
               respuesta= utilES.pedirNumero("0 SALIR \n1 JUGAR OTRA RONDA");

           }while (respuesta!=0);

       } catch (Exception e) {
           System.out.println(e.getMessage());
       }
    }
}