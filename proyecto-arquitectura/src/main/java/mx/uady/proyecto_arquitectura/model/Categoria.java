package mx.uady.proyecto_arquitectura.model;

import java.text.Normalizer;
import java.util.Locale;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonValue;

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

    Categoria(String nombre) {
        this.nombre = nombre;
    }

    @JsonValue
    public String getNombre() {
        return nombre;
    }
    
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

    private static String normalizar(String valor) {
        String sinAcentos = Normalizer.normalize(valor, Normalizer.Form.NFD)
                .replaceAll("\\p{M}", "");
        return sinAcentos.toLowerCase(Locale.ROOT);
    }
}
