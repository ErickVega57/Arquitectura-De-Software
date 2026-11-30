package mx.uady.proyecto_arquitectura.repositorio;

/**
 * Interfaz genérica que define las operaciones básicas de persistencia (Create, Read, Update, Delete).
 *
 * @param <T> La entidad del modelo de datos sobre la que operará el repositorio.
 */
public interface CRUD<T> {

    /**
     * Crea un nuevo registro en la base de datos.
     * @param entidad Objeto con los datos a persistir.
     * @return Objeto guardado con su ID autogenerado.
     */
    T create(T entidad);

    /**
     * Lee un registro de la base de datos.
     * @param entidad Objeto que contiene el ID o filtro de búsqueda.
     * @return El objeto encontrado.
     */
    T read(T entidad);

    /**
     * Elimina un registro de la base de datos.
     * @param id El identificador único del registro a borrar.
     * @return El ID del registro eliminado.
     */
    Long delete(Long id);

    /**
     * Actualiza los datos de un registro existente.
     * @param entidad Objeto con los nuevos datos a guardar.
     * @return El objeto actualizado.
     */
    T update(T entidad);
}