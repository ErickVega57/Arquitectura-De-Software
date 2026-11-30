package mx.uady.proyecto_arquitectura.exceptions;

import org.springframework.http.HttpStatus;

/**
 * Excepción personalizada para manejar errores de conexión o ejecución en la base de datos.
 */
public class BaseDeDatosException extends RuntimeException {
    private final HttpStatus status;

    /**
     * Constructor de la excepción.
     *
     * @param mensaje El detalle del error ocurrido.
     * @param status El código de estado HTTP asociado al error.
     */
    public BaseDeDatosException(String mensaje, HttpStatus status) {
        super(mensaje);
        this.status = status;
    }

    /**
     * Obtiene el estado HTTP de la excepción.
     * @return El código de estado de Spring.
     */
    public HttpStatus getStatus() {
        return status;
    }
}