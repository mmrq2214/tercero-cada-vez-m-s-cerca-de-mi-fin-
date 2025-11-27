package Examen.mRuales.progra;

public class Libro extends Recurso{
    private String genero;

    public Libro(String titulo, String autor, String isbn, double precio, boolean disponible, String genero) {
        super(titulo, autor, isbn, precio, disponible);
        this.genero = genero;
    }

    public String getGenero() {
        return genero;
    }

    public void setGenero(String genero) {
        this.genero = genero;
    }

    @Override
    public String toString() {
        return "Libro{" +
                "genero='" + genero + '\'' +
                "titulo="+ getTitulo()+ '\'' +
                "autor="+ getAutor()+ '\'' +
                "isbn="+ getIsbn()+ '\'' +
                "precio="+ getPrecio()+ '\'' +
                "Disponibilidad="+ isDisponible()+ '\'' +


                '}';
    }
}
