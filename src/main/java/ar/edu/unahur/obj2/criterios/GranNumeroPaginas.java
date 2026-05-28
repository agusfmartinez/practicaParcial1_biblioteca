package ar.edu.unahur.obj2.criterios;

import ar.edu.unahur.obj2.libros.ILibro;

public class GranNumeroPaginas implements ICriterio {
    private Integer minimoPaginas;


    public GranNumeroPaginas(Integer minimoPaginas) {
        this.minimoPaginas = minimoPaginas;
    }


    @Override
    public Boolean leGusta(ILibro libro) {
        return Boolean.valueOf(libro.getPaginas() > minimoPaginas);
    }
    
    
}
