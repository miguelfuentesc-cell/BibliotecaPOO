import java.util.ArrayList;
import java.util.Scanner;

public class Biblioteca {

    private ArrayList<Libro> libros;
    private ArrayList<Usuario> usuarios;

    public Biblioteca() {
        libros = new ArrayList<>();
        usuarios = new ArrayList<>();
    }

    public void registrarUsuario(Usuario usuario) {
        usuarios.add(usuario);
    }

    public void agregarLibro(Libro libro) {
        libros.add(libro);
    }

    public Usuario buscarUsuario(String id) {
        for (Usuario u : usuarios) {
            if (u.getIdentificacion().equals(id)) {
                return u;
            }
        }
        return null;
    }

    public Libro buscarLibro(String titulo) {
        for (Libro l : libros) {
            if (l.getTitulo().equalsIgnoreCase(titulo)) {
                return l;
            }
        }
        return null;
    }

    public void mostrarLibrosDisponibles() {
        System.out.println("\nLibros disponibles:");
        for (Libro l : libros) {
            if (l.isDisponible()) {
                System.out.println("- " + l.getTitulo());
            }
        }
    }

    // ================= MAIN =================

    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);
        Biblioteca biblioteca = new Biblioteca();

        // Agregar algunos libros al sistema
        biblioteca.agregarLibro(new Libro("Clean Code", "Robert Martin", 2008, "111"));
        biblioteca.agregarLibro(new Libro("El Principito", "Antoine", 1943, "222"));
        biblioteca.agregarLibro(new Libro("Cien Años de Soledad", "Gabo", 1967, "333"));

        System.out.println("=== SISTEMA DE BIBLIOTECA ===");

        // Registro de usuario
        System.out.print("Ingrese su nombre: ");
        String nombre = scanner.nextLine();

        System.out.print("Ingrese su identificación: ");
        String id = scanner.nextLine();

        Usuario usuarioActual = new Usuario(nombre, id);
        biblioteca.registrarUsuario(usuarioActual);

        int opcion;

        do {
            System.out.println("\n---- MENÚ ----");
            System.out.println("1. Ver libros disponibles");
            System.out.println("2. Prestar libro");
            System.out.println("3. Devolver libro");
            System.out.println("4. Ver mis libros");
            System.out.println("5. Salir");
            System.out.print("Seleccione una opción: ");

            opcion = scanner.nextInt();
            scanner.nextLine(); // limpiar buffer

            switch (opcion) {

                case 1:
                    biblioteca.mostrarLibrosDisponibles();
                    break;

                case 2:
                    System.out.print("Ingrese el título del libro a prestar: ");
                    String tituloPrestar = scanner.nextLine();
                    Libro libroPrestar = biblioteca.buscarLibro(tituloPrestar);

                    if (libroPrestar != null) {
                        usuarioActual.solicitarPrestamo(libroPrestar);
                    } else {
                        System.out.println("Libro no encontrado.");
                    }
                    break;

                case 3:
                    System.out.print("Ingrese el título del libro a devolver: ");
                    String tituloDevolver = scanner.nextLine();
                    Libro libroDevolver = biblioteca.buscarLibro(tituloDevolver);

                    if (libroDevolver != null) {
                        usuarioActual.devolverLibro(libroDevolver);
                    } else {
                        System.out.println("Libro no encontrado.");
                    }
                    break;

                case 4:
                    usuarioActual.mostrarLibrosPrestados();
                    break;

                case 5:
                    System.out.println("Gracias por usar el sistema.");
                    break;

                default:
                    System.out.println("Opción inválida.");
            }

        } while (opcion != 5);

        scanner.close();
    }
}