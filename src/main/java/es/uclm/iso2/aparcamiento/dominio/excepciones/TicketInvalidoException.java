package es.uclm.iso2.aparcamiento.dominio.excepciones;

/**
 * Excepción base que indica que los datos de un ticket de aparcamiento no son válidos.
 *
 * <p>Es comprobada (checked) para que quien calcule un coste esté obligado a tratar
 * el caso de un ticket incorrecto.</p>
 */
public abstract class TicketInvalidoException extends Exception {

    private static final long serialVersionUID = 1L;

    /**
     * @param mensaje descripción del problema
     */
    protected TicketInvalidoException(String mensaje) {
        super(mensaje);
    }
}
