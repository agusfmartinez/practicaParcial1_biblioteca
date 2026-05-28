package ar.edu.unahur.obj2.temas;

import ar.edu.unahur.obj2.libros.ILibro;

public class CienciaFiccion extends TemasDecorator{

    public CienciaFiccion(ILibro libro) {
        super(libro);
    }

    @Override
    protected String doTema() {
        return "Ciencia Ficcion";
    }
    
}
