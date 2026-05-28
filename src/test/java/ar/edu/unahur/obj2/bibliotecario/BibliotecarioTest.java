package ar.edu.unahur.obj2.bibliotecario;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;

import org.junit.jupiter.api.Test;

import ar.edu.unahur.obj2.criterios.BestSeller;
import ar.edu.unahur.obj2.criterios.ICriterio;
import ar.edu.unahur.obj2.excepciones.ExcepcionFechaPublicacion;
import ar.edu.unahur.obj2.lectores.Lector;
import ar.edu.unahur.obj2.libros.ILibro;
import ar.edu.unahur.obj2.libros.Libro;
import ar.edu.unahur.obj2.temas.Autobiografia;
import ar.edu.unahur.obj2.temas.CienciaFiccion;
import ar.edu.unahur.obj2.temas.Fantasia;
import ar.edu.unahur.obj2.temas.Misterio;
import ar.edu.unahur.obj2.temas.TemasDecorator;

public class BibliotecarioTest {
    @Test
    void dadoUnLibro_arrojaExcepcionPorNoCumplirFechaDePublicacion() {
       
        assertThrows(ExcepcionFechaPublicacion.class, 
            ()-> new Libro("Narnia", "Lewis", 800, 2028)
        
        );
    }

    @Test
    void dadoUnLibro_seAgregaALaListaDelBibliotecario() {
        ILibro libroNarnia = new Libro("Narnia", "Lewis", 800, 1950);

        Bibliotecario bibliotecario = Bibliotecario.getInstance();
        bibliotecario.agregarLibro(libroNarnia);

        assertTrue(bibliotecario.existeLibro(libroNarnia));
    } 

    @Test
    void dadoUnLector_SePermiteCambiarDeCriterioDeLectura() {
        
        ICriterio nuevoCriterio = new BestSeller(List.of("Narnia","Harry Potter"));

        Lector lector = new Lector(123456789);

        lector.setCriterioLectura(nuevoCriterio);

        assertEquals(nuevoCriterio, lector.getCriterioLectura());

    }

    @Test
    void dadoUnBibliotecario_visitaAUnLector_AgregaLibroYclasificaCorrectamenteElLibro_segunSuCriterioDeLectura() {
        ILibro libroNarnia = new Libro("Narnia", "Lewis", 800, 1950);

        Bibliotecario bibliotecario = Bibliotecario.getInstance();
        bibliotecario.agregarLibro(libroNarnia);

        ICriterio nuevoCriterio = new BestSeller(List.of("Narnia","Harry Potter"));
        Lector lector = new Lector(123456789);
        lector.setCriterioLectura(nuevoCriterio);

        bibliotecario.visitarLector(lector);

        assertEquals(lector.getLibros().get(0).getTitulo(), libroNarnia.getTitulo());
    }    

    @Test
    void dadoUnBibliotecario_visitaAUnLectorYCambiaElTemaDelLibro() {
        ILibro libroNarnia = new Libro("Narnia", "Lewis", 800, 1950);

        TemasDecorator libroNarniaFantasia = new Fantasia(libroNarnia);
        TemasDecorator libroNarniaFantasiMisterio = new Misterio(libroNarniaFantasia);
        TemasDecorator libroNarniaFantasiMisterioAutobiografia = new Autobiografia(libroNarniaFantasiMisterio);
        TemasDecorator libroNarniaFantasiMisterioAutobiografiaCFiccion = new CienciaFiccion(libroNarniaFantasiMisterioAutobiografia);

        assertEquals("Narnia tema: Fantasia tema: Misterio tema: Autobiografia tema: Ciencia Ficcion", libroNarniaFantasiMisterioAutobiografiaCFiccion.getTitulo());

    }    

}
