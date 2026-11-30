package es.uclm.iso2.aparcamiento.dominio.excepciones;

/**
 * Se lanza cuando la fecha/hora de entrada o la de salida es {@code null}.
 */
public class FechaNulaException extends TicketInvalidoException {

    private static final long serialVersionUID = 1L;

    /** Nombre del campo que llegó nulo ("entrada" o "salida"). */
    private final String campo;

    /**
     * @param campo nombre del campo nulo ("entrada" o "salida")
     */
    public FechaNulaException(String campo) {
        super("La fecha/hora de " + campo + " no puede ser nula");
        this.campo = campo;
    }

    /**
     * @return nombre del campo que llegó nulo
     */
    public String getCampo() {
        return campo;
    }
}
