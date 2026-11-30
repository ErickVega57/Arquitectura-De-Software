package mx.uady.proyecto_arquitectura.model;

import java.math.BigDecimal;

/**
 * Entidad que representa un Producto dentro del inventario de la juguetería.
 */
public class Producto {

    private Integer id;
    private String nombre;
    private BigDecimal precio;
    private Integer stock;
    private String nombreImagen;
    private Categoria categoria;

    /**
     * Constructor vacío para crear una instancia de Producto sin inicializar sus atributos.
     */
    public Producto() {
    }

    /**
     * Constructor completo para crear un Producto con todos sus atributos.
     *
     * @param id El identificador único del producto.
     * @param nombre El nombre comercial del producto.
     * @param precio El precio de venta del producto.
     * @param stock La cantidad de unidades disponibles.
     * @param nombreImagen El nombre del archivo de imagen asociado.
     * @param categoria La categoría a la que pertenece el producto.
     */
    public Producto(Integer id, String nombre, BigDecimal precio, Integer stock, String nombreImagen, Categoria categoria) {
        this.id = id;
        this.nombre = nombre;
        this.precio = precio;
        this.stock = stock;
        this.nombreImagen = nombreImagen;
        this.categoria = categoria;
    }

    /**
     * Constructor para crear un Producto nuevo antes de ser persistido (sin ID generado).
     *
     * @param nombre El nombre comercial del producto.
     * @param precio El precio de venta del producto.
     * @param stock La cantidad de unidades disponibles.
     * @param nombreImagen El nombre del archivo de imagen asociado.
     * @param categoria La categoría a la que pertenece el producto.
     */
    public Producto(String nombre, BigDecimal precio, Integer stock, String nombreImagen, Categoria categoria) {
        this(null, nombre, precio, stock, nombreImagen, categoria);
    }

    /**
     * Obtiene el identificador del producto.
     * @return El ID del producto.
     */
    public Integer getId() {
        return id;
    }

    /**
     * Asigna un identificador al producto.
     * @param id El nuevo ID a asignar.
     */
    public void setId(Integer id) {
        this.id = id;
    }

    /**
     * Obtiene el nombre del producto.
     * @return El nombre del producto.
     */
    public String getNombre() {
        return nombre;
    }

    /**
     * Asigna un nombre al producto.
     * @param nombre El nombre a asignar.
     */
    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    /**
     * Obtiene el precio del producto.
     * @return El precio de venta.
     */
    public BigDecimal getPrecio() {
        return precio;
    }

    /**
     * Asigna un precio al producto.
     * @param precio El precio a asignar.
     */
    public void setPrecio(BigDecimal precio) {
        this.precio = precio;
    }

    /**
     * Obtiene el stock disponible del producto.
     * @return La cantidad en stock.
     */
    public Integer getStock() {
        return stock;
    }

    /**
     * Asigna el stock del producto.
     * @param stock La cantidad en stock a asignar.
     */
    public void setStock(Integer stock) {
        this.stock = stock;
    }

    /**
     * Obtiene el nombre del archivo de imagen del producto.
     * @return El nombre de la imagen.
     */
    public String getNombreImagen() {
        return nombreImagen;
    }

    /**
     * Asigna el nombre del archivo de imagen del producto.
     * @param nombreImagen El nombre del archivo a asignar.
     */
    public void setNombreImagen(String nombreImagen) {
        this.nombreImagen = nombreImagen;
    }

    /**
     * Obtiene la categoría a la que pertenece el producto.
     * @return La categoría del producto.
     */
    public Categoria getCategoria() {
        return categoria;
    }

    /**
     * Asigna la categoría al producto.
     * @param categoria La categoría a asignar.
     */
    public void setCategoria(Categoria categoria) {
        this.categoria = categoria;
    }
}