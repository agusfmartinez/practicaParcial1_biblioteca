package ar.edu.unahur.obj2.lectores;

import java.util.ArrayList;
import java.util.List;

import ar.edu.unahur.obj2.criterios.CualquierGenero;
import ar.edu.unahur.obj2.criterios.ICriterio;
import ar.edu.unahur.obj2.libros.ILibro;

public class Lector {
    private final Integer dni;
    private ICriterio criterioLectura = new CualquierGenero();
    private final List<ILibro> libros = new ArrayList<>();

    public Lector(Integer dni) {
        this.dni = dni;
    }

    public ICriterio getCriterioLectura() {
        return criterioLectura;
    }

    public void setCriterioLectura(ICriterio criterioLectura) {
        this.criterioLectura = criterioLectura;
    }

    public List<ILibro> getLibros() {
        return libros;
    }

    public void agregarLibro(ILibro libro){
        libros.add(libro);
    }
    
    public Boolean leGustaLibro(ILibro libro){
        return Boolean.valueOf(criterioLectura.leGusta(libro));
    }

    
}
