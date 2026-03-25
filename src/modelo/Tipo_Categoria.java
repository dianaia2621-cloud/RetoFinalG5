package modelo;

public enum Tipo_Categoria {
    DRAMA("Drama"),
    TERROR("Terror"),
    FANTASIA("Fantasía"),
    ROMANCE("Romance"),
    AUTO_AYUDA("Auto Ayuda");

    private final String descripcion;

    Tipo_Categoria(String descripcion) {
        this.descripcion = descripcion;
    }

    public String getDescripcion() {
        return descripcion;
    }
}
