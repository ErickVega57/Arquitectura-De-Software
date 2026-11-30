package mx.uady.proyecto_arquitectura.controller.vista;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;

/**
 * Controlador encargado de servir las vistas HTML (Frontend) de la aplicación.
 */
@Controller 
public class VistaController {

    /**
     * Intercepta la ruta raíz ("/") para cargar la página principal.
     *
     * @return El nombre del archivo HTML estático principal (index.html).
     */
    @GetMapping("/")
    public String mostrarIndex(){
        return "index.html";
    }
}