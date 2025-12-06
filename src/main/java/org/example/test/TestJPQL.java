package org.example.test;

import jakarta.persistence.Tuple;
import org.example.entity.Libro;
import org.example.util.HibernateUtil;
import org.hibernate.Session;
import org.hibernate.query.Query;

import java.util.List;
import java.util.stream.Stream;

public class TestJPQL {
    public static void main(String[] args) {
        //persist(insertar), remove(delete), merge(update), get/find
        //JPQL
        //Criteria
        try(Session session = HibernateUtil.getSessionFactory().openSession()){
            /**
             * Quiero el nombre del autor cuyo detalle del libro es el id 1;
             * imprimir el nombre de los autores y la cantidad de libros en los que ha participado
             */

            String query1 = "SELECT a.nombre FROM DetalleLibro d JOIN d.libro l JOIN l.autores la JOIN la.autor a WHERE d.id = ?1";
            String query2 = "SELECT la.autor.nombre, COUNT (la.autor) FROM LibroAutor la GROUP BY la.autor";
            Query<String> queryTest = session.createQuery(query2, String.class);
            queryTest.setParameter(1,1L);
            List<String> rs = queryTest.getResultList();
            Query<Tuple> query3 = session.createQuery(query1,Tuple.class);
            Stream<Tuple> tuples = query3.getResultStream();
            //imprimir los libros que tengan capitulos de introduccion
            //String jpql = "SELECT l FROM Libro l WHERE l.titulo LIKE :tituloParcial";
            //String jpql = "SELECT l FROM Libro l WHERE l.titulo LIKE ?1";
            //String jpql = "SELECT l FROM Libro l JOIN capitulos capi WHERE capi.titulo LIKE ?1";
            String jpql = "SELECT l.titulo, l.detalleLibro.resumen FROM Libro l";
            //hago join con el campo que declaré en la entidad libro
            //no a la tabla
            //String jpql = "SELECT l FROM Libro l"; //Libro se refiere a la entidad no a la tabla
            Query<Tuple> query = session.createQuery(jpql, Tuple.class);
            query.setParameter(1, "%Introduccion%");
            System.out.println(query.getResultList());

            //query.setParameter("tituloParcial" , "%Java%");
            /*query.setParameter(1 , "%Java%");
            Query<Tuple> query1 = session.createQuery(jpql, Tuple.class);
            query.setParameter(1,"%Java%");

            List<Libro> libros = query.getResultList();
            System.out.println(libros);
            */

        }
    }
}
