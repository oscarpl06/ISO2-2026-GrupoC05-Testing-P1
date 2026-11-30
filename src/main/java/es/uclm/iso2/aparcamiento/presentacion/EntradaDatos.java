package es.uclm.iso2.aparcamiento.presentacion;

/**
 * Origen de los datos que introduce el usuario.
 */
public interface EntradaDatos {

    /**
     * Lee una línea de texto.
     *
     * @return la línea leída, sin el salto de línea
     * @throws FinDeEntradaException si ya no hay más datos que leer
     */
    String leerLinea() throws FinDeEntradaException;
}
