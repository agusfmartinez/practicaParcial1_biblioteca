package ar.edu.unahur.obj2.libros;

import ar.edu.unahur.obj2.excepciones.ExcepcionFechaPublicacion;

public class Libro implements ILibro {
    private String titulo;
    private String autor;
    private Integer paginas;
    private Integer anioPublicacion;
    
    public Libro(String titulo, String autor, Integer paginas, Integer anioPublicacion) {
        if (anioPublicacionValido(anioPublicacion)){
            this.titulo = titulo;
            this.autor = autor;
            this.paginas = paginas;
            this.anioPublicacion = anioPublicacion;
        } else {
            throw new ExcepcionFechaPublicacion("El anio de publicacion no puede menor a 0 o mayor a 2026.");
        }
    }

    private Boolean anioPublicacionValido(Integer anioPublicacion){
        return Boolean.valueOf(0 < anioPublicacion && anioPublicacion <= 2026);
    }

    @Override
    public String getTitulo() {
        return titulo;
    }

    @Override
    public String getAutor() {
        return autor;
    }

    @Override
    public Integer getPaginas() {
        return paginas;
    }

    @Override
    public Integer getAnioPublicacion() {
        return anioPublicacion;
    }

    @Override
    public Boolean esClasico() {
        return Boolean.valueOf((2026 - anioPublicacion) >= 50);
    }

}
