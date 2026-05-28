package ar.edu.unahur.obj2.temas;

import ar.edu.unahur.obj2.libros.ILibro;

public class Misterio extends TemasDecorator{

    public Misterio(ILibro libro) {
        super(libro);
    }

    @Override
    protected String doTema() {
        return "Misterio";
    }
    
}
