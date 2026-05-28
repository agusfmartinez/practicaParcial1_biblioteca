package ar.edu.unahur.obj2.criterios;

import ar.edu.unahur.obj2.libros.ILibro;

public class Clasico implements ICriterio {

    @Override
    public Boolean leGusta(ILibro libro) {
        return Boolean.valueOf(libro.esClasico());
    }
    
}
