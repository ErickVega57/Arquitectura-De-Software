package mx.uady.proyecto_arquitectura.exceptions;

import java.util.Map;

import org.springframework.http.ResponseEntity;
import org.springframework.http.converter.HttpMessageNotReadableException;
import org.springframework.web.method.annotation.MethodArgumentTypeMismatchException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

@RestControllerAdvice 
public class ManejadorExceptions {
    
    @ExceptionHandler(ProductoException.class)
    public ResponseEntity<?> manejadorProductoException(ProductoException pe){
        return ResponseEntity.status(pe.getStatus()).body(
            Map.of(
                "mensaje", pe.getMessage()
            )
        );
    }

    @ExceptionHandler(HttpMessageNotReadableException.class)
    public ResponseEntity<?> manejadorCuerpoInvalido(HttpMessageNotReadableException exception) {
        return ResponseEntity.badRequest().body(
            Map.of("mensaje", "El cuerpo de la petición contiene datos JSON inválidos")
        );
    }

    @ExceptionHandler(MethodArgumentTypeMismatchException.class)
    public ResponseEntity<?> manejadorParametroInvalido(MethodArgumentTypeMismatchException exception) {
        return ResponseEntity.badRequest().body(
            Map.of("mensaje", "El ID debe ser un número entero válido")
        );
    }

}
