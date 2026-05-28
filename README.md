# Practica Parcial 1 de Objetos II

## Consideraciones Iniciales

- El código entregado debe compilar obligatoriamente. Un parcial entregado cuyo código no compila queda desaprobado automáticamente.

- Se realizará un control exhaustivo, incluyendo distintas herramientas de análisis estático de código para identificar posibles copias entre las soluciones entregadas.

- La solución debe aplicar patrones de diseño apropiados para la problemática planteada.

- El código entregado debe tener los test suficientes que garantice el correcto funcionamiento de la solución que propone el alumno y que alcancen al menos un 75% de cobertura del dominio.

- No se aceptan entregas fuera de plazo ni que no estén correctamente subidas al repositorio del classroom de la materia.

# 📚 Sistema de Bibliotecas 📖

Un bibliotecario nos ha pedido que modelemos un sistema que le permita gestionar los libros y las recomendaciones a los lectores. Nuestro bibliotecario siempre intenta que todos los lectores encuentren un libro divertido o interesante. 📘

---

## 🎯 ¿Te gusta el Libro?

Cada lector tiene un **criterio de libros** que le gustan. Existen los siguientes criterios:

- 📚 **Cualquier Género**: cualquier libro le gusta. Es el criterio por defecto de todos los lectores, ya que el bibliotecario no conoce de antemano sus gustos.
- 📖 **Gran Número de Páginas**: le gustan los libros que tengan más de una cierta cantidad mínima de páginas.
- 💵 **Best Sellers**: quieren que el libro esté en la lista de best sellers del año.
- 🔍 **Clásicos de la Literatura**: le gustan los libros que han sido considerados clásicos.

---

## 📔 Libros

Los libros tienen definido un **título**, **autor**, **número de páginas** y **año de publicación**. Actualmente solo nos interesa gestionar libros en este contexto. Se define que un libro es **clásico** si tiene al menos 50 años de publicación. 
Además, se pueden agregar **temas** relacionados a los libros, para que el bibliotecario pueda dar recomendaciones más pertinentes. Por ahora se conocen los siguientes temas y más adelante nuestro sistema debe soportar agregar más:
- Ciencia Ficción
- Misterio
- Autobiografía
- Fantasía

## 👥 Lectores

De los lectores solo nos interesa conocer su **DNI** 🪪 y el **criterio** de libro que les gusta. Cada lector puede cambiar su criterio cuando lo desee.  
Su **DNI, en cambio, nunca se puede cambiar**.  
También lleva el registro de los **libros recomendados** 📚. Cada lector debe poder decir la lista de los libros recomendados y su información relevante.

---

## 📚 El Bibliotecario

El bibliotecario es quien nos encargó el sistema y quien tiene la **lista de libros disponibles** 📕. 
Se permite agregar nuevos libros.

Cuando el bibliotecario ejecuta la acción de **visitar a un lector**, ocurre lo siguiente:

- Busca en su lista el **primer libro adecuado** que encuentre para el lector.
- Según su criterio, le puede agregar un tema o varios temas relacionados (y adaptativos) para dirigir al lector.
- En caso de que **ningún libro resulte adecuado**, se debe generar una recomendación de emergencia con:

  - **título**: “El Gran Libro de Historias"
  - **autor**: en este caso es el nombre del bibliotecario.
  - **número de páginas**: 300
  - **publicación**: 2023
  
## Restricciones de Diseño
- No se permite modificar los libros existentes cada vez que el bibliotecario decide agregar un tema al momento de recomendarlo al lector.
- El sistema debe quedar preparado para incorporar nuevos temas en el futuro sin romper código existente.
- Las responsabilidades deben estar correctamente distribuidas entre objetos.

## Tests a Realizar

Para asegurar un correcto funcionamiento del sistema y lograr al menos un 75% de cobertura del dominio, se deben implementar los siguientes tests:

1. Test para verificar que se pueden agregar libros a la biblioteca.
2. Test para asegurar que los lectores pueden cambiar su criterio de libro.
3. Test para comprobar que los libros son clasificados correctamente según el criterio establecido por el lector.
4. Test para validar que la recomendación de emergencia se genera adecuadamente cuando no se encuentran libros que cumplan con el criterio del lector.
5. Test para verificar que se pueden agregar temas a los libros sin alterar los existentes.
6. Test de cobertura que asegure que los libros clásicos son identificados correctamente basándose en el año de publicación.