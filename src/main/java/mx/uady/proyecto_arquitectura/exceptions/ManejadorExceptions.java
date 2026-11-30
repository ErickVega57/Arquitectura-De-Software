package mx.uady.proyecto_arquitectura.exceptions;

import java.util.Map;

import org.springframework.http.ResponseEntity;
import org.springframework.http.converter.HttpMessageNotReadableException;
import org.springframework.web.method.annotation.MethodArgumentTypeMismatchException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

/**
 * Interceptor global de excepciones para los controladores REST.
 * Captura las excepciones lanzadas en el código y devuelve respuestas JSON controladas.
 */
@RestControllerAdvice 
public class ManejadorExceptions {
    
    /**
     * Intercepta las excepciones personalizadas de negocio (ProductoException).
     *
     * @param pe La excepción lanzada.
     * @return Una respuesta HTTP estructurada con el mensaje de error.
     */
    @ExceptionHandler(ProductoException.class)
    public ResponseEntity<?> manejadorProductoException(ProductoException pe){
        return ResponseEntity.status(pe.getStatus()).body(
            Map.of(
                "mensaje", pe.getMessage()
            )
        );
    }

    /**
     * Intercepta errores cuando el JSON enviado en la petición está mal formado.
     *
     * @param exception La excepción de Spring para JSON inválido.
     * @return Respuesta 400 Bad Request.
     */
    @ExceptionHandler(HttpMessageNotReadableException.class)
    public ResponseEntity<?> manejadorCuerpoInvalido(HttpMessageNotReadableException exception) {
        return ResponseEntity.badRequest().body(
            Map.of("mensaje", "El cuerpo de la petición contiene datos JSON inválidos")
        );
    }

    /**
     * Intercepta errores cuando un parámetro de la URL (como el ID) no coincide con el tipo esperado.
     *
     * @param exception La excepción de incompatibilidad de tipo.
     * @return Respuesta 400 Bad Request con mensaje explicativo.
     */
    @ExceptionHandler(MethodArgumentTypeMismatchException.class)
    public ResponseEntity<?> manejadorParametroInvalido(MethodArgumentTypeMismatchException exception) {
        return ResponseEntity.badRequest().body(
            Map.of("mensaje", "El ID debe ser un número entero válido")
        );
    }
}