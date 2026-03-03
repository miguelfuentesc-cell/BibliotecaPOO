public class Libro {

    private String titulo;
    private String autor;
    private int añoPublicacion;
    private String isbn;
    private boolean disponible;


    public Libro(String titulo, String autor, int añoPublicacion, String isbn) {
        this.titulo = titulo;
        this.autor = autor;
        this.añoPublicacion = añoPublicacion;
        this.isbn = isbn;
        this.disponible = true; // siempre inicia disponible
    }

    // Metodo para prestar libro
    public boolean prestar() {
        if (disponible) {
            disponible = false;
            return true;
        } else {
            return false;
        }
    }

    // Metodo para devolver libro
    public void devolver() {
        disponible = true;
    }

    // Getters
    public String getTitulo() {
        return titulo;
    }

    public String getAutor() {
        return autor;
    }

    public boolean isDisponible() {
        return disponible;
    }

    // Mostrar información
    public void mostrarInfo() {
        System.out.println("Título: " + titulo +
                " | Autor: " + autor +
                " | Año: " + añoPublicacion +
                " | ISBN: " + isbn +
                " | Disponible: " + disponible);
    }
}