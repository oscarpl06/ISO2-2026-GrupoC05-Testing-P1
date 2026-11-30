package es.uclm.iso2.aparcamiento.presentacion;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.nio.charset.StandardCharsets;

/**
 * Lee los datos del usuario desde un flujo de entrada (normalmente el teclado, {@code System.in}).
 */
public class LectorTeclado implements EntradaDatos {

    private final BufferedReader lector;

    /**
     * @param entrada flujo del que se leen los datos
     */
    public LectorTeclado(InputStream entrada) {
        this.lector = new BufferedReader(new InputStreamReader(entrada, StandardCharsets.UTF_8));
    }

    @Override
    public String leerLinea() throws FinDeEntradaException {
        String linea;
        try {
            linea = lector.readLine();
        } catch (IOException e) {
            throw new FinDeEntradaException(e);
        }
        if (linea == null) {
            throw new FinDeEntradaException();
        }
        return linea.trim();
    }
}
