package ar.edu.unahur.obj2.temas;

import ar.edu.unahur.obj2.libros.ILibro;

public class Fantasia extends TemasDecorator{

    public Fantasia(ILibro libro) {
        super(libro);
    }

    @Override
    protected String doTema() {
        return "Fantasia";
    }
    
}
