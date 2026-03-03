import java.util.ArrayList;

public class Usuario {

    private String nombre;
    private String identificacion;
    private ArrayList<Libro> librosPrestados;

    public Usuario(String nombre, String identificacion) {
        this.nombre = nombre;
        this.identificacion = identificacion;
        this.librosPrestados = new ArrayList<>();
    }

    public String getIdentificacion() {
        return identificacion;
    }

    public String getNombre() {
        return nombre;
    }

    public void solicitarPrestamo(Libro libro) {
        if (librosPrestados.size() >= 3) {
            System.out.println("No puede tener más de 3 libros prestados.");
            return;
        }

        if (libro.prestar()) {
            librosPrestados.add(libro);
            System.out.println("Libro prestado correctamente.");
        } else {
            System.out.println("El libro no está disponible.");
        }
    }

    public void devolverLibro(Libro libro) {
        if (librosPrestados.remove(libro)) {
            libro.devolver();
            System.out.println("Libro devuelto correctamente.");
        } else {
            System.out.println("Usted no tiene ese libro.");
        }
    }

    public void mostrarLibrosPrestados() {
        System.out.println("Libros prestados:");
        for (Libro libro : librosPrestados) {
            System.out.println("- " + libro.getTitulo());
        }
    }
}