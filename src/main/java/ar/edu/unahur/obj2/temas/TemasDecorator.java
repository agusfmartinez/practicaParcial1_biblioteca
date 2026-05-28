package ar.edu.unahur.obj2.temas;

import ar.edu.unahur.obj2.libros.ILibro;

public abstract class TemasDecorator implements ILibro{
    private final ILibro libro;

    public TemasDecorator(ILibro libro) {
        this.libro = libro;
    }

    // template method
    @Override
    public String getTitulo() {
        return libro.getTitulo() + " tema: " + doTema();
    }

    protected abstract String doTema();

    @Override
    public String getAutor() {
        return libro.getAutor();
    }

    @Override
    public Integer getPaginas() {
        return libro.getPaginas();
    }

    @Override
    public Integer getAnioPublicacion() {
        return libro.getAnioPublicacion();
    }

    @Override
    public Boolean esClasico() {
        return libro.esClasico();
    }

}
