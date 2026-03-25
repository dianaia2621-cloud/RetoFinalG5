package modelo;

public class PrestamoLibro {

    private int idPrestamo;
    private int idLibro;

    public PrestamoLibro() {}

    public PrestamoLibro(int idPrestamo, int idLibro) {
        this.idPrestamo = idPrestamo;
        this.idLibro = idLibro;
    }

    public int getIdPrestamo() {
        return idPrestamo;
    }

    public void setIdPrestamo(int idPrestamo) {
        this.idPrestamo = idPrestamo;
    }

    public int getIdLibro() {
        return idLibro;
    }

    public void setIdLibro(int idLibro) {
        this.idLibro = idLibro;
    }
}
