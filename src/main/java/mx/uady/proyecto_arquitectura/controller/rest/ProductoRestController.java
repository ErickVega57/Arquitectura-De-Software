package mx.uady.proyecto_arquitectura.controller.rest;

import java.util.List;
import java.util.Map;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import mx.uady.proyecto_arquitectura.exceptions.ProductoException;
import mx.uady.proyecto_arquitectura.model.Producto;
import mx.uady.proyecto_arquitectura.service.ProductoService;

/**
 * Controlador REST que expone los endpoints de la API de Productos.
 * Procesa las peticiones HTTP (GET, POST, PUT, DELETE) provenientes del Frontend.
 */
@RestController 
@RequestMapping ("/api/productos")
public class ProductoRestController {

    private final ProductoService servicio;

    /**
     * Constructor del controlador.
     *
     * @param servicio El servicio de productos inyectado.
     */
    public ProductoRestController(ProductoService servicio) {
        this.servicio = servicio;
    }

    /**
     * Lista todos los productos registrados.
     *
     * @return Una respuesta HTTP 200 con un mapa que contiene un mensaje de éxito y la lista de productos.
     */
    @GetMapping
    public ResponseEntity<?> listarTodos(){
        List<Producto> productos = servicio.obtenerTodos();
        return ResponseEntity.ok(
            Map.of(
                "mensaje", "Productos listados correctamente",
                "productos", productos
            )
        );
    }

    /**
     * Obtiene un producto por su ID.
     *
     * @param id El identificador del producto en la ruta URL.
     * @return Una respuesta HTTP 200 con el producto encontrado.
     */
    @GetMapping("/{id}")
    public ResponseEntity<?> obtenerPorId(@PathVariable Long id) {
        Producto producto = servicio.obtenerPorId(id);
        return ResponseEntity.ok(
            Map.of(
                "mensaje", "Producto consultado correctamente",
                "producto", producto
            )
        );
    }

    /**
     * Crea y registra un nuevo producto en el sistema.
     *
     * @param producto El cuerpo JSON del producto enviado por el Frontend.
     * @return Una respuesta HTTP 201 (Created) con el producto guardado y su ID asignado.
     */
    @PostMapping
    public ResponseEntity<?> crear(@RequestBody Producto producto) {
        Producto creado = servicio.guardar(producto);
        return ResponseEntity.status(HttpStatus.CREATED).body(
            Map.of(
                "mensaje", "Producto creado correctamente",
                "producto", creado
            )
        );
    }

    /**
     * Actualiza un producto existente.
     *
     * @param id El identificador a modificar desde la ruta URL.
     * @param producto El cuerpo JSON con los nuevos datos.
     * @return Una respuesta HTTP 200 con el producto modificado.
     * @throws ProductoException Si los datos enviados son inválidos.
     */
    @PutMapping("/{id}")
    public ResponseEntity<?> actualizar(@PathVariable Long id, @RequestBody Producto producto) {
        if (id == null || id < 1 || id > Integer.MAX_VALUE) {
            throw new ProductoException("El ID del producto debe ser un entero positivo", HttpStatus.BAD_REQUEST);
        }
        if (producto == null) {
            throw new ProductoException("El producto es requerido", HttpStatus.BAD_REQUEST);
        }
        producto.setId(id.intValue());
        Producto actualizado = servicio.actualizaProducto(producto);
        return ResponseEntity.ok(
            Map.of(
                "mensaje", "Producto actualizado correctamente",
                "producto", actualizado
            )
        );
    }

    /**
     * Elimina un producto por su ID.
     *
     * @param id El identificador del producto a eliminar en la ruta URL.
     * @return Una respuesta HTTP 200 confirmando la eliminación.
     */
    @DeleteMapping("/{id}")
    public ResponseEntity<?> eliminar(@PathVariable Long id) {
        servicio.eliminarProducto(id);
        return ResponseEntity.ok(
            Map.of(
                "mensaje", "Producto eliminado correctamente"
            )
        );
    }
}