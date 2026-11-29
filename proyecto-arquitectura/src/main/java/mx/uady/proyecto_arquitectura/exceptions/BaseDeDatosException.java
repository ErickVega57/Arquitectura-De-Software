package mx.uady.proyecto_arquitectura.exceptions;


import org.springframework.http.HttpStatus;

public class BaseDeDatosException extends RuntimeException {
    private final HttpStatus status;

    public BaseDeDatosException(String mensaje, HttpStatus status) {
        super(mensaje);
        this.status = status;
    }

    public HttpStatus getStatus() {
        return status;
    }
}
