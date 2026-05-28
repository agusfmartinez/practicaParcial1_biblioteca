package ar.edu.unahur.obj2.temas;

import ar.edu.unahur.obj2.libros.ILibro;

public class Autobiografia extends TemasDecorator{

    public Autobiografia(ILibro libro) {
        super(libro);
    }

    @Override
    protected String doTema() {
        return "Autobiografia";
    }
    
}
