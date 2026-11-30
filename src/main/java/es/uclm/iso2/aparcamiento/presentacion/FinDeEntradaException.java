package es.uclm.iso2.aparcamiento.presentacion;

/**
 * Indica que la entrada de datos se ha agotado (p. ej., Ctrl+D o fin de fichero).
 */
public class FinDeEntradaException extends Exception {

    private static final long serialVersionUID = 1L;

    /**
     * Crea la excepción con un mensaje fijo.
     */
    public FinDeEntradaException() {
        super("No hay más datos de entrada");
    }

    /**
     * @param causa error de lectura que provocó el fin de la entrada
     */
    public FinDeEntradaException(Throwable causa) {
        super("Error al leer los datos de entrada", causa);
    }
}
