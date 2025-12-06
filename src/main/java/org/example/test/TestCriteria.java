package org.example.test;

import jakarta.persistence.PersistenceException;
import jakarta.persistence.Tuple;
import jakarta.persistence.criteria.*;
import org.example.dao.LibroDAO;
import org.example.dto.AutorDTO;
import org.example.dto.NumAutorNombreLibroDTO;
import org.example.entity.*;
import org.example.util.HibernateUtil;
import org.hibernate.Session;

/**
 * JPA --> Especificación
 * Hibernate --> ORM
 * -- Mapeo de entidades --> @
 * -- Fichero de configuración
 * -- JPQL
 * -- Criteria
 *
 * * DAO --> Data Access Object
 * * Service -->
 */
public class TestCriteria {

    public static void main(String[] args) {

        //JPQL --> JPA
        /*
        - CriteriaBuilder --> fabrica para crear componentes de query
        CriteriaQuery --> donde se contruye la query. Se contruye utilizando bloques: Predicate, Order, Expression
        y Selection.
         */
        try(Session session = HibernateUtil.getSessionFactory().openSession()){
            try{
                //Voy a obtener todos los autores
                CriteriaBuilder builder = session.getCriteriaBuilder();
                CriteriaQuery<Autor> criteriaQuery = builder.createQuery(Autor.class);
                //COMO EL FROM SQL
                Root<Autor> rootAutor = criteriaQuery.from(Autor.class);
                criteriaQuery.select(rootAutor)
                        .where(builder.like(rootAutor.get("nombre"), "P%"))
                        .orderBy(builder.asc(rootAutor.get("nombre")));
                System.out.println(session.createQuery(criteriaQuery).getResultList());

                //TODO nombre del libro y nombre de los capitulos que son de Introduccion
                CriteriaBuilder builder1 = session.getCriteriaBuilder();
                CriteriaQuery<Tuple> criteriaQuery1 = builder1.createQuery(Tuple.class);
                Root<Libro> libroRoot = criteriaQuery1.from(Libro.class);
                Join<Libro, Capitulo> joinCapitulo = libroRoot.join("capitulos", JoinType.INNER);
                criteriaQuery1.multiselect(libroRoot.get("titulo"), joinCapitulo.get("titulo"))
                        .where(builder1.like(joinCapitulo.get("titulo"), "%Introduccion%"));
                System.out.println(session.createQuery(criteriaQuery1).getResultList());

                //TODO nombre y rol de los autores que han escrito el libro Java Guide
                CriteriaBuilder builder2 = session.getCriteriaBuilder();
                CriteriaQuery<AutorDTO> criteriaQuery2 = builder2.createQuery(AutorDTO.class);
                Root<Autor> autorRoot = criteriaQuery2.from(Autor.class);
                Join<Autor, LibroAutor> libroAutorJoin = autorRoot.join("libros");
                Join<LibroAutor, Libro> libroJoin = libroAutorJoin.join("libro");
                criteriaQuery2.multiselect(autorRoot.get("nombre"),
                        libroAutorJoin.get("rol"))
                        .where(builder2.equal(libroJoin.get("titulo"), "Java Guide"));
                System.out.println(session.createQuery(criteriaQuery2).getResultList());
        /*
        TODO mostrar el numero de autores por libro, y tambien muestro el nombre del libro
         */
                CriteriaBuilder builder3 = session.getCriteriaBuilder();
                CriteriaQuery<Tuple> criteria = builder3.createTupleQuery();
                //CriteriaQuery<NumAutorNombreLibroDTO> nombreLibroDTOCriteriaQuery = builder3.createQuery(NumAutorNombreLibroDTO.class);
                Root<Libro> root = criteria.from(Libro.class);
                Join<Libro, LibroAutor> joinL = root.join("autores");
                criteria
                        .multiselect(root.get("titulo"), builder3.count(joinL))
                        .groupBy(root.get("id"));
                System.out.println(session.createQuery(criteria).getResultList());
        /*
            Obtener los títulos de libros y su promedio de puntuación, pero solo para libros con más de 5
            reseñas y un promedio superior a 4.5. Muéstralos (títulos y promedios).
         */
                //Agrupar por libros
                CriteriaBuilder builder10 = session.getCriteriaBuilder();
                CriteriaQuery<Tuple> tupleCritQuery = builder10.createTupleQuery();
                Root<Libro> root1 = tupleCritQuery.from(Libro.class);
                Join<Libro, Resenya> joinResenya = root1.join("resenya");
                criteria.multiselect(root1.get("titulo"), builder10.avg(joinResenya.get("puntuacion")))
                        .groupBy(root1.get("id"))
                        .having(builder10.and(
                                builder10.greaterThan(builder10.avg(joinResenya.get("puntuacion")),4.5),
                                builder10.greaterThan(builder.count(joinResenya.get("id")), 5L)
                        ));
                System.out.println(session.createQuery(tupleCritQuery).getResultList());
            /*
            Ejercicio12
             */
                CriteriaBuilder builder12 = session.getCriteriaBuilder();
                CriteriaQuery<Tuple> criteriaQuery12 = builder12.createTupleQuery();
                Root<Libro> root12 = criteriaQuery12.from(Libro.class);
                Join<Libro, Capitulo> join = root12.join("capitulos");
                criteriaQuery12.multiselect(
                        root12.get("titulo"),
                        builder12.sum(join.get("numeroPaginas"))
                                )

                        .where(builder12.greaterThan(join.get("numeroPaginas"), 20))
                        .groupBy(root12.get("id"));
                System.out.println(session.createQuery(criteriaQuery12).getResultList());
            /*
            Ejercicio11
            Nombre y numero de los libros que han escrito, pero solo autores que han colaborado con otros autores en al menos un libro
             */
                CriteriaBuilder builder13 = session.getCriteriaBuilder();
                CriteriaQuery<Tuple> criteriaQuery13 = builder13.createTupleQuery();
                Root<LibroAutor> root3 = criteriaQuery13.from(LibroAutor.class);
                Join<LibroAutor, Autor> autorJoin = root3.join("autor");
                Join<LibroAutor, Libro> libroJoin3 = root12.join("libro");
                Join<Libro, LibroAutor> libroAutorDesdeLibro = libroJoin3.join("autores");
                criteriaQuery13.multiselect(
                        autorJoin.get("nombre"),
                        builder13.countDistinct(root3.get("libro"))
                )
                        .where(builder13.notEqual(root3.get("autor"), libroAutorDesdeLibro.get("autor")))
                        .groupBy(autorJoin.get("id"))
                        .having(builder13.greaterThan(builder13.countDistinct(root3.get("libro")),1L));

            }catch (PersistenceException e){
                e.printStackTrace();
            }
        }
    }
}
