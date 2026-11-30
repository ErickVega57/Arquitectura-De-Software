package mx.uady.proyecto_arquitectura.repositorio;

public interface CRUD<T> {

    T create(T entidad);
    T read(T entidad);
    Long delete(Long id);
    T update(T entidad);
}
