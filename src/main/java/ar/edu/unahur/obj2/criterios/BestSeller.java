package ar.edu.unahur.obj2.criterios;

import java.util.List;

import ar.edu.unahur.obj2.libros.ILibro;

public class BestSeller implements ICriterio {
    private final List<String> bestSeller;


    public BestSeller(List<String> bestSeller) {
        this.bestSeller = bestSeller;
    }


    @Override
    public Boolean leGusta(ILibro libro) {
        return Boolean.valueOf(bestSeller.contains(libro.getTitulo()));
    }
    
}
