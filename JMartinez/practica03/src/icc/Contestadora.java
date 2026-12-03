/** 
 * Objetivo: ejercitar trabajos con arreglos de onbjetos mediante la creacion y manupulacion de los mismos en el desarrollo de un problema
   cuya solucion requiere el uso de arreglos de objetos.´
 * Descripcion general: Programa que simula, de manera muy simple, una contestadora de telefono con capacidad para 10 mensajes. 
   Lo que hace es guardar mensajes en ella, "leerlos" (es decir mostrarlos) en el orden en que se reciben y marcarlos como borrados.
 * @author Martinez Padron Jorge Gabriel
 * @version 1a edicion
 */

import java.util.Scanner;
public class Contestadora {

    /** Atributo que contiene un arreglo de objetos de tipo Mensaje */
    Mensaje  mensajes[];
    
    /** Constructor por omision, que crea una contestadora con capacidad para 10 mensajes */
    public Contestadora() {

        mensajes = new Mensaje[10];
    }

    /** Constructor que crea una contestadora con capacidad para mensajes indicado en el parametro */
    public Contestadora(int length) {
        mensajes = new Mensaje[length];
    }

    /** Metodo que recibe y lo agrega a la contestadora */
    public void agregarMensaje (Mensaje mensaje) {
        for (int i = 0; i < mensajes.length; i++) {
            if (mensajes[i] == null || mensajes[i].fueEscuchado() == true) {
                mensajes[i] = mensaje;
                return;
            }
        }
        System.out.println("La Contestadora está llena!");
    }

    /** Metodo que "escucha" el mensaje mas reciente que no haya sido escuchado */
    public void escucharMensaje() {
        for (int i = mensajes.length - 1; i >= 0; i--) {
            if (mensajes[i] != null && mensajes[i].fueEscuchado() == false) {
                System.out.println("El mensaje mas reciente es: " + mensajes[i].escuchar());
                return;
            }
        }  
        System.out.println("No hay mensajes sin escuchar");
    }

    /** Metodo que "escucha" todos los mensajes que no hayan sido escuchados y en caso de que no haya menseajes muestra que no hay mensajes */
    public void escucharMensajes() {
    int guardados = 0;
    int escuchados = 0;

    for (int i = 0; i < mensajes.length; i++) {
        if (mensajes[i] != null) {
            guardados++;
            if (mensajes[i].fueEscuchado() == false) {
                System.out.println("Mensaje " + (i + 1) + ": " + mensajes[i].escuchar());
                escuchados++;
            }
        }
    }

    if (guardados == 0) {
        System.out.println("No hay mensajes");
    } else {
        System.out.println(escuchados + " mensaje(s) escuchados");
    }
}


    /** Metodo main */
    public static void main(String[] args) {

        Contestadora contestadora = new Contestadora();

        Scanner scanner = new Scanner(System.in);

        boolean continuar = true;
        while (continuar) { 

            System.out.println();
            System.out.println("Contestadora");
            System.out.println("1. Agregar mensaje");
            System.out.println("2. Revisar mensaje reciente");
            System.out.println("3. Revisar mensajes");
            System.out.println("4. Salir");
            System.out.print("Seleccione una opción --> ");

            int opcion = scanner.nextInt();
            scanner.nextLine(); // Limpiar el scanner

            if (opcion == 1) {
                System.out.print("Ingrese el mensaje: ");
                String contenido = scanner.nextLine();
                Mensaje mensaje = new Mensaje(contenido);
               
                contestadora.agregarMensaje(mensaje);
            } else if (opcion == 2) {
                System.out.println();
                contestadora.escucharMensaje();
            } else if (opcion == 3) {
                System.out.println();
                contestadora.escucharMensajes();
            } else if (opcion == 4) {
                continuar = false;
            } else {
                System.out.println("Opción inválida, porfavor seleccione una opción válida.");
            }

        }
    }
}
