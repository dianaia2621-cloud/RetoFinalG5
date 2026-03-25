package modelo;

public class Categoria {

    private int idCategoria;
    private Tipo_Categoria tipoCategoria;
    private String descripcion;

    public Categoria() {}

    public Categoria(int idCategoria, String tipoCategoria, String descripcion) {
        this.idCategoria = idCategoria;
        this.tipoCategoria = Tipo_Categoria.valueOf(tipoCategoria.toUpperCase().replace(" ", "_"));
        this.descripcion = descripcion;
    }

    public int getIdCategoria() {
        return idCategoria;
    }

    public void setIdCategoria(int idCategoria) {
        this.idCategoria = idCategoria;
    }

    public Tipo_Categoria getTipoCategoria() {
        return tipoCategoria;
    }

    public void setTipoCategoria(Tipo_Categoria tipoCategoria) {
        this.tipoCategoria = tipoCategoria;
    }

    public String getDescripcion() {
        return descripcion;
    }

    public void setDescripcion(String descripcion) {
        this.descripcion = descripcion;
    }
}
