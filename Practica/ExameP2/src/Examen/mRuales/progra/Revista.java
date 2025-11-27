package Examen.mRuales.progra;

public class Revista extends Recurso{
    private int numPaginas;

    public Revista(String titulo, String autor, String isbn, double precio, boolean disponible, int numPaginas) {
        super(titulo, autor, isbn, precio, disponible);
        this.numPaginas = numPaginas;
    }

    public int getNumPaginas() {
        return numPaginas;
    }

    public void setNumPaginas(int numPaginas) {
        this.numPaginas = numPaginas;
    }

    @Override
    public String toString() {
        return "Revista{" +
                "numPaginas=" + numPaginas +
                "titulo="+ getTitulo()+ '\'' +
                "autor="+ getAutor()+ '\'' +
                "isbn="+ getIsbn()+ '\'' +
                "precio="+ getPrecio()+ '\'' +
                "Disponibilidad="+ isDisponible()+ '\'' +
                '}';
    }
}
