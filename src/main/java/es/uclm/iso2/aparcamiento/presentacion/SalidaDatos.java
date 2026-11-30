package es.uclm.iso2.aparcamiento.presentacion;

/**
 * Destino de los mensajes que se muestran al usuario.
 */
public interface SalidaDatos {

    /**
     * Muestra un texto sin salto de línea final (p. ej., para pedir un dato).
     *
     * @param texto texto a mostrar
     */
    void escribir(String texto);

    /**
     * Muestra un texto seguido de un salto de línea.
     *
     * @param texto texto a mostrar
     */
    void escribirLinea(String texto);

    /**
     * Muestra un mensaje de error.
     *
     * @param mensaje descripción del error
     */
    void escribirError(String mensaje);
}
