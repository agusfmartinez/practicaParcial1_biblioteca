package ar.edu.unahur.obj2.bibliotecario;

import java.util.ArrayList;
import java.util.List;

import ar.edu.unahur.obj2.lectores.Lector;
import ar.edu.unahur.obj2.libros.ILibro;
import ar.edu.unahur.obj2.libros.Libro;

// singleton
public class Bibliotecario {
    private static Bibliotecario instance = new Bibliotecario();
    private static List<ILibro> librosDisponibles = new ArrayList<>();
    private static String nombreAutor = "Ricardo Iorio";
    
    private Bibliotecario() {
    }

    public static Bibliotecario getInstance() {
        return instance;
    }

    public void agregarLibro(ILibro libro){
        librosDisponibles.add(libro);
    }

    public void quitarLibro(ILibro libro){
        librosDisponibles.remove(libro);
    }

    public Boolean existeLibro(ILibro libro){
        return Boolean.valueOf(librosDisponibles.contains(libro));
    }

    public void visitarLector(Lector lector){
        ILibro libroRecomendado = librosDisponibles.stream()
        .filter(l -> lector.leGustaLibro(l))
        .findFirst()
        .orElse(new Libro("El Gran Libro de Historias", nombreAutor, 300, 2023));

        if(existeLibro(libroRecomendado)){
            quitarLibro(libroRecomendado);
        }

        lector.agregarLibro(libroRecomendado);
    }
    
}
