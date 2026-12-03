/** 
 * Objetivo: ejercitar trabajos con arreglos de onbjetos mediante la creacion y manupulacion de los mismos en el desarrollo de un problema
   cuya solucion requiere el uso de arreglos de objetos.´
 * Descripcion general: Programa que simula, de manera muy simple, una contestadora de telefono con capacidad para 10 mensajes. 
   Lo que hace es guardar mensajes en ella, "leerlos" (es decir mostrarlos) en el orden en que se reciben y marcarlos como borrados.
 * @author Martinez Padron Jorge Gabriel
 * @version 1a edicion
 */

public class Mensaje {

    /** Atributo donde guarda el contenido del mensaje */
    String contenido;

    /** Atributo que indica si el mensaje ya fue escuchado o no */
    boolean escuchado;

    /** Constructor que recibe el contenido de un mensaje y que deje al atributo escuchado en false */
    public Mensaje (String contenido) {
      this.contenido = contenido;
      this.escuchado = false;
    }

    /** Constructor que recibe el contenido y el estado de escuchado de un mensaje */
    public Mensaje(String contenido, boolean escuchado) {
        this.contenido = contenido;
        this.escuchado = escuchado;
    }

    /** Metodo que devuelve el contenido del mensaje */
    public String getContenido() {
        return this.contenido;
    }

    /** Metodo que devuelve el estado de escuchado del mensaje */
    public boolean getEscuchado() {
        return this.escuchado;
    }

    /** Metodo que establece el contenido del mensaje */
    public void setContenido(String contenido) {
        this.contenido = contenido;
    }

    /** Metodo que establece el estado de escuchado del mensaje */
    public void setEscuchado(Boolean escuchado) {
        this.escuchado = escuchado; 
    }

    /** Metodo que devuelve el contenido del mensaje y lo marca como escuchado (true) */
    public String escuchar() {
        this.escuchado = true;
        return getContenido();

    }

    /** Metodo que verifica el valor actual del booleano escuchado */
    public boolean fueEscuchado() {
        if (this.escuchado == true) {
            return true;
        } else {
            return false;  
    }
    }

    


  }