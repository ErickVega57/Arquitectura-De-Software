package mx.uady.proyecto_arquitectura.exceptions;

import org.springframework.http.HttpStatus;

/**
 * Excepción personalizada para manejar errores de validación y reglas de negocio
 * relacionados con la entidad Producto.
 */
public class ProductoException extends RuntimeException {

    private final HttpStatus status;

    /**
     * Constructor de la excepción.
     *
     * @param mensaje El mensaje descriptivo del error de validación.
     * @param status  El código de estado HTTP correspondiente al error (ej. 400 Bad Request).
     */
    public ProductoException(String mensaje, HttpStatus status) {
        super(mensaje);
        this.status = status;
    }

    /**
     * Obtiene el código de estado HTTP asociado al error.
     *
     * @return El código de estado de Spring.
     */
    public HttpStatus getStatus() {
        return status;
    }
}
