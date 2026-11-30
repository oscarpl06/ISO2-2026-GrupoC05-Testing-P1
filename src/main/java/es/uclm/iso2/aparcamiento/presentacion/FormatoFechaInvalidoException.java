package es.uclm.iso2.aparcamiento.presentacion;

/**
 * Indica que el texto introducido no tiene el formato de fecha/hora esperado.
 */
public class FormatoFechaInvalidoException extends Exception {

    private static final long serialVersionUID = 1L;

    /** Texto que no se pudo interpretar. */
    private final String texto;

    /**
     * @param texto  texto que no se pudo interpretar
     * @param patron patrón de fecha/hora esperado
     */
    public FormatoFechaInvalidoException(String texto, String patron) {
        super("'" + texto + "' no es una fecha/hora válida; use el formato " + patron);
        this.texto = texto;
    }

    /**
     * @return texto que no se pudo interpretar
     */
    public String getTexto() {
        return texto;
    }
}
