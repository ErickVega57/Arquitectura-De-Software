package mx.uady.proyecto_arquitectura.service;

import java.util.List;
import java.util.Objects;

import java.math.BigDecimal;

import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;

import mx.uady.proyecto_arquitectura.exceptions.ProductoException;
import mx.uady.proyecto_arquitectura.model.Producto;
import mx.uady.proyecto_arquitectura.repositorio.ProductoRepository;

@Service 
public class ProductoService {

    private final ProductoRepository repositorio;

    private final List<String> formatosImagen = List.of(
        ".png",
        ".jpeg",
        ".jpg"
    ); 

    public ProductoService(ProductoRepository repositorio) {
        this.repositorio = repositorio;
    }

    public List<Producto> obtenerTodos(){
        return repositorio.obtenerTodos();
    }

    public Producto guardar(Producto producto){
        // no se valida id
        if(!imagenEsValida(producto.getNombreImagen())){
            throw new ProductoException("El nombre de la imágen no es válido", HttpStatus.BAD_REQUEST);
        }

        return repositorio.create(producto);
    }

    
    public Producto actualizaProducto(Producto producto){
        if(!imagenEsValida(producto.getNombreImagen())){
            throw new ProductoException("El nombre de la imágen no es válido", HttpStatus.BAD_REQUEST);
        }

        return repositorio.update(producto);
    }

    public int eliminarProducto(Long id){
        //validar id

        return repositorio.delete(id);
    }

    private boolean idEsValido(){
        //mayor a 0
        return true;
    }

    private boolean nombreEsValido(){
        return true;
    }

    private boolean imagenEsValida(String imagen){

        if (imagen == null) {
            return false;
        }

        String nombreMinusculas = imagen.toLowerCase();
        return formatosImagen.stream()
                .filter(Objects::nonNull)
                .map(String::toLowerCase)
                .anyMatch(nombreMinusculas::endsWith);
    }

    private boolean stockEsValido(Integer stock){
        // mayor a 0
        return true;
    }

    private boolean precioEsValido(BigDecimal precio){
        return true;
    }

    private boolean categoriaEsValida(String categoria){
        return true;
    }

    //El ID debe estar vacío cuando llega
    private void idValido(Producto producto) {
        if (producto.getId() == null || producto.getId() <= 0) {
            throw new ProductoException("El ID debe ser válido para actualizar.");
        }
    }

    private void stockValido(Producto producto){
        
        if (producto.getStock() == null) {
            throw new ProductoException("El stock es obligatorio.");
        }

        if (producto.getStock() < 0) {
            throw new ProductoException("El stock debe ser mayor o igual a 0.");
        }
    }

    private void categoriaValida(Producto producto){
        if (producto.getCategoria() == null) {
            throw new ProductoException("La categoría es obligatoria.");
        }
    }

    private void precioValido(Producto producto){
        if (producto.getPrecio().compareTo(new BigDecimal("0.50")) < 0) {
            throw new ProductoException("El precio debe ser mayor o igual a $0.50.");
        }
    }

    private void nombreValido(Producto producto) {
        if (producto.getNombre() == null || producto.getNombre().trim().isEmpty()) {
            throw new ProductoException("El nombre del producto es obligatorio.");
        }
    }

}
