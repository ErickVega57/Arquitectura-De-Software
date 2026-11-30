package mx.uady.proyecto_arquitectura.repositorio;

import java.sql.PreparedStatement;
import java.sql.Statement;
import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.core.RowMapper;
import org.springframework.jdbc.support.GeneratedKeyHolder;
import org.springframework.jdbc.support.KeyHolder;
import org.springframework.stereotype.Repository;

import mx.uady.proyecto_arquitectura.exceptions.ProductoException;
import mx.uady.proyecto_arquitectura.model.Categoria;
import mx.uady.proyecto_arquitectura.model.Producto;

/**
 * Repositorio de datos para la entidad Producto.
 * Implementa las operaciones CRUD comunicándose con la base de datos MySQL mediante JdbcTemplate.
 */
@Repository 
public class ProductoRepository implements CRUD<Producto> {

    private final JdbcTemplate jdbcTemplate;

    /**
     * Objeto que mapea las filas devueltas por MySQL a instancias de Producto.
     */
    private static final RowMapper<Producto> PRODUCTO_ROW_MAPPER = (rs, rowNum) -> new Producto(
        rs.getInt("id"),
        rs.getString("nombre"),
        rs.getBigDecimal("precio"),
        rs.getInt("stock"),
        rs.getString("nombre_imagen"),
        Categoria.fromString(rs.getString("categoria"))
    );

    /**
     * Constructor del repositorio.
     *
     * @param jdbcTemplate El motor de acceso a base de datos de Spring Boot.
     */
    public ProductoRepository(JdbcTemplate jdbcTemplate) {
        this.jdbcTemplate = jdbcTemplate;
    }
    
    /**
     * Devuelve todos los productos de la tabla inventario.
     *
     * @return Lista completa de productos registrados.
     */
    public List<Producto> obtenerTodos(){
        String sql = "SELECT id, nombre, precio, stock, nombre_imagen, categoria FROM inventario";
        return jdbcTemplate.query(sql, PRODUCTO_ROW_MAPPER);
    }

    /**
     * Inserta un nuevo producto en el inventario.
     *
     * @param producto Objeto con los datos del nuevo producto.
     * @return El mismo producto con su ID autogenerado.
     */
    @Override
    public Producto create(Producto producto) {
        String sql = "INSERT INTO inventario(nombre, precio, stock, nombre_imagen, categoria) values (?,?,?,?,?)";
        
        KeyHolder keyHolder = new GeneratedKeyHolder();

        jdbcTemplate.update(connection -> {
            PreparedStatement ps = connection.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS);
            ps.setString(1, producto.getNombre());
            ps.setBigDecimal(2, producto.getPrecio());
            ps.setInt(3, producto.getStock());
            ps.setString(4, producto.getNombreImagen());
            ps.setString(5, producto.getCategoria().getNombre());
            return ps;
        }, keyHolder);

        Number key = keyHolder.getKey();
        Integer idGenerado = key != null ? key.intValue() : null;

        return new Producto(
            idGenerado,
            producto.getNombre(),
            producto.getPrecio(),
            producto.getStock(),
            producto.getNombreImagen(),
            producto.getCategoria()
        );
    }

    /**
     * Consulta un producto específico por su ID.
     *
     * @param producto Objeto que contiene el ID a consultar.
     * @return El producto obtenido de la base de datos.
     * @throws ProductoException Si el ID buscado no existe.
     */
    @Override
    public Producto read(Producto producto) {
        String sql = "SELECT id, nombre, precio, stock, nombre_imagen, categoria FROM inventario WHERE id = ?";
        List<Producto> resultados = jdbcTemplate.query(sql, PRODUCTO_ROW_MAPPER, producto.getId());
        if (resultados.isEmpty()) {
            throw new ProductoException("No se encontró un producto con ese ID", HttpStatus.NOT_FOUND);
        }
        return resultados.getFirst();
    }

    /**
     * Borra un producto del inventario de forma física.
     *
     * @param id El identificador del producto a borrar.
     * @return El ID del producto eliminado.
     * @throws ProductoException Si el ID a eliminar no se encuentra.
     */
    @Override
    public Long delete(Long id) {
        String sql = "DELETE FROM inventario WHERE id = ?";
        
        int filasAfectadas = jdbcTemplate.update(sql, id);

        if(filasAfectadas == 0){
            throw new ProductoException("No se encontró un producto con ese ID", HttpStatus.NOT_FOUND);
        }

        return id;
    }

    /**
     * Sobrescribe los datos de un producto en el inventario.
     *
     * @param producto Objeto con el ID a modificar y los nuevos campos.
     * @return El producto guardado tras la modificación.
     * @throws ProductoException Si el ID a editar no existe en la base de datos.
     */
    @Override
    public Producto update(Producto producto) {
        String sql = """
            UPDATE inventario
            SET nombre = ?, precio = ?, stock = ?, nombre_imagen = ?, categoria = ?
            WHERE id = ?
            """;
        int filasAfectadas = jdbcTemplate.update(
            sql,
            producto.getNombre(),
            producto.getPrecio(),
            producto.getStock(),
            producto.getNombreImagen(),
            producto.getCategoria().getNombre(),
            producto.getId()
        );
        if(filasAfectadas < 1){
            throw new ProductoException("No se encontró un producto con ese ID", HttpStatus.NOT_FOUND);
        }
        return producto;
    }
}
