package mx.uady.proyecto_arquitectura.service;

import java.math.BigDecimal;
import java.util.List;
import java.util.Objects;

import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;

import mx.uady.proyecto_arquitectura.exceptions.ProductoException;
import mx.uady.proyecto_arquitectura.model.Producto;
import mx.uady.proyecto_arquitectura.repositorio.ProductoRepository;

/**
 * Servicio encargado de la lógica de negocio y reglas de validación.
 * Intermediario entre los controladores REST y el Repositorio de base de datos.
 */
@Service 
public class ProductoService {

    private final ProductoRepository repositorio;

    /**
     * Lista inmutable con las extensiones de archivos de imagen soportadas.
     */
    private final List<String> formatosImagen = List.of(
        ".png",
        ".jpeg",
        ".jpg"
    ); 

    /**
     * Constructor para la inyección de dependencias.
     *
     * @param repositorio Repositorio JDBC para operaciones CRUD.
     */
    public ProductoService(ProductoRepository repositorio) {
        this.repositorio = repositorio;
    }

    /**
     * Solicita al repositorio el listado general de inventario.
     *
     * @return Lista completa de productos registrados.
     */
    public List<Producto> obtenerTodos(){
        return repositorio.obtenerTodos();
    }

    /**
     * Valida el formato del ID y recupera los datos de un producto.
     *
     * @param id El identificador único del producto a buscar.
     * @return El objeto Producto encontrado.
     * @throws ProductoException Si el ID tiene un formato negativo o inválido.
     */
    public Producto obtenerPorId(Long id) {
        idValido(id);
        if (id > Integer.MAX_VALUE) {
            throw new ProductoException("El ID del producto debe ser un entero positivo", HttpStatus.BAD_REQUEST);
        }
        Producto consulta = new Producto();
        consulta.setId(id.intValue());
        return repositorio.read(consulta);
    }

    /**
     * Ejecuta todas las reglas de negocio sobre un producto nuevo y lo persiste.
     *
     * @param producto Instancia del producto nuevo a registrar.
     * @return El producto guardado en base de datos.
     */
    public Producto guardar(Producto producto){
        productoRequerido(producto);
        nombreValido(producto);
        precioValido(producto);
        stockValido(producto);
        imagenValida(producto);
        categoriaValida(producto);
        return repositorio.create(producto);
    }

    /**
     * Valida todas las reglas y parámetros de un producto para guardarle sus actualizaciones.
     *
     * @param producto Objeto del producto con sus propiedades modificadas y su ID original.
     * @return El producto resultante de la modificación en la base de datos.
     */
    public Producto actualizaProducto(Producto producto){
        productoRequerido(producto);
        idValido(producto);
        nombreValido(producto);
        precioValido(producto);
        stockValido(producto);
        imagenValida(producto);
        categoriaValida(producto);
        return repositorio.update(producto);
    }

    /**
     * Valida la legitimidad del ID y solicita su eliminación.
     *
     * @param id El ID del producto que se desea borrar.
     * @return El ID que se eliminó satisfactoriamente.
     * @throws ProductoException Si el ID es inválido antes de llegar a base de datos.
     */
    public Long eliminarProducto(Long id){
        idValido(id);
        if (id > Integer.MAX_VALUE) {
            throw new ProductoException("El ID del producto debe ser un entero positivo", HttpStatus.BAD_REQUEST);
        }
        return repositorio.delete(id);
    }

    // --- MÉTODOS DE VALIDACIÓN DE REGLAS DE NEGOCIO ---

    private void productoRequerido(Producto producto) {
        if (producto == null) {
            throw new ProductoException("El producto es requerido.", HttpStatus.BAD_REQUEST);
        }
    }

    private boolean imagenEsValida(String imagen){
        if (imagen == null) return false;
        String nombreMinusculas = imagen.toLowerCase();
        return formatosImagen.stream()
                .filter(Objects::nonNull)
                .map(String::toLowerCase)
                .anyMatch(nombreMinusculas::endsWith);
    }

    private void imagenValida(Producto producto){
        if(!imagenEsValida(producto.getNombreImagen())){
            throw new ProductoException("El nombre de la imágen no es válido", HttpStatus.BAD_REQUEST);
        }
    }

    private void idValido(Producto producto) {
        if (producto.getId() == null || producto.getId() <= 0) {
            throw new ProductoException("El ID debe ser válido para actualizar.", HttpStatus.BAD_REQUEST);
        }
    }

    private void idValido(Long id){
        if (id == null || id <= 0) {
            throw new ProductoException("El ID del producto debe ser un entero positivo", HttpStatus.BAD_REQUEST);
        }
    }

    private void stockValido(Producto producto){
        if (producto.getStock() == null) {
            throw new ProductoException("El stock es obligatorio.", HttpStatus.BAD_REQUEST);
        }
        if (producto.getStock() < 0) {
            throw new ProductoException("El stock debe ser mayor o igual a 0.", HttpStatus.BAD_REQUEST);
        }
    }

    private void categoriaValida(Producto producto){
        if (producto.getCategoria() == null) {
            throw new ProductoException("La categoría es obligatoria.", HttpStatus.BAD_REQUEST);
        }
    }

    private void precioValido(Producto producto){
        if (producto.getPrecio() == null) {
            throw new ProductoException("El precio es obligatorio.", HttpStatus.BAD_REQUEST);
        }
        if (producto.getPrecio().compareTo(new BigDecimal("0.50")) < 0) {
            throw new ProductoException("El precio debe ser mayor o igual a $0.50.", HttpStatus.BAD_REQUEST);
        }
    }

    /**
     * Valida que el nombre del producto no esté vacío.
     *
     * @param producto El producto a validar.
     * @throws ProductoException Si el nombre es nulo o está en blanco.
     */
    private void nombreValido(Producto producto) {
        if (producto.getNombre() == null || producto.getNombre().trim().isEmpty()) {
            throw new ProductoException("El nombre del producto es obligatorio.", HttpStatus.BAD_REQUEST);
        }
    }

}