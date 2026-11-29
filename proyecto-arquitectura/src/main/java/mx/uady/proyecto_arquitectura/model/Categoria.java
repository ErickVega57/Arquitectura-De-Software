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

    public String getNombre() {
        return nombre;
    }
}
