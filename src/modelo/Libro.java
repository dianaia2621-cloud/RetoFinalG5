package modelo;

public class Libro {
	private int idLibro;
	private String titulo;
	private String autor;
	private int anio;
	private boolean disponible;

	public Libro(int idLibro, String titulo, String autor, int anio, boolean disponible) {
		this.idLibro = idLibro;
		this.titulo = titulo;
		this.autor = autor;
		this.anio = anio;
		this.disponible = disponible;

	}

	public int getIdLibro() {
		return idLibro;
	}

	public void setIdLibro(int idLibro) {
		this.idLibro = idLibro;
	}

	public String getTitulo() {
		return titulo;
	}

	public void setTitulo(String titulo) {
		this.titulo = titulo;
	}

	public String getAutor() {
		return autor;
	}

	public void setAutor(String autor) {
		this.autor = autor;
	}

	public int getAnio() {
		return anio;
	}

	public void setAnio(int anio) {
		this.anio = anio;
	}

	public boolean isDisponible() {
		return disponible;
	}

	public void setDisponible(boolean disponible) {
		this.disponible = disponible;
	}
}
