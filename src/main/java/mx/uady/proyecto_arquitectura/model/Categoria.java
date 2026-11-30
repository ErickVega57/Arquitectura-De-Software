package mx.uady.proyecto_arquitectura.model;

import java.text.Normalizer;
import java.util.Locale;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonValue;

/**
 * Enumerador que define las categorías permitidas para los productos en el inventario.
 */
public enum Categoria {
    CONSTRUCCION("Construcción"),
    FIGURAS_DE_ACCION("Figuras de acción"),
    JUEGOS_DE_MESA("Juegos de mesa"),
    JUGUETES_EDUCATIVOS("Juguetes educativos"),
    MANUALIDADES("Manualidades"),
    MUNECAS("Muñecas"),
    PELUCHES("Peluches"),
    PRIMERA_INFANCIA("Primera infancia"),
    VEHICULOS("Vehículos"),
    JUGUETES_DE_AIRE_LIBRE("Juguetes de aire libre");

    private final String nombre;

    /**
     * Constructor del enumerador.
     *
     * @param nombre El nombre legible de la categoría.
     */
    Categoria(String nombre) {
        this.nombre = nombre;
    }

    /**
     * Obtiene el nombre legible de la categoría para su serialización en JSON.
     *
     * @return El nombre de la categoría.
     */
    @JsonValue
    public String getNombre() {
        return nombre;
    }
    
    /**
     * Convierte una cadena de texto en un valor del enumerador Categoria, 
     * ignorando mayúsculas, minúsculas y acentos.
     *
     * @param texto El texto de la categoría recibido desde el cliente.
     * @return La constante del enumerador correspondiente.
     * @throws IllegalArgumentException Si el texto es nulo, vacío o no coincide con ninguna categoría.
     */
    @JsonCreator
    public static Categoria fromString(String texto) {
        if (texto == null || texto.isBlank()) {
            throw new IllegalArgumentException("La categoría no puede ser nula o vacía.");
        }

        String normalizado = normalizar(texto.trim());

        for (Categoria categoria : values()) {
            if (normalizar(categoria.name()).equals(normalizado)
                    || normalizar(categoria.nombre).equals(normalizado)) {
                return categoria;
            }
        }

        throw new IllegalArgumentException("No se encontró la categoría: " + texto);
    }

    /**
     * Normaliza un texto eliminando acentos y convirtiéndolo a minúsculas.
     *
     * @param valor El texto original.
     * @return El texto normalizado.
     */
    private static String normalizar(String valor) {
        String sinAcentos = Normalizer.normalize(valor, Normalizer.Form.NFD)
                .replaceAll("\\p{M}", "");
        return sinAcentos.toLowerCase(Locale.ROOT);
    }
}