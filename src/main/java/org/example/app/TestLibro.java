package org.example.app;

import jakarta.persistence.PersistenceException;
import org.example.entity.Capitulo;
import org.example.entity.Libro;
import org.example.util.HibernateUtil;
import org.hibernate.Session;

public class TestLibro {

    public static void main(String[] args) {
        try(Session session = HibernateUtil.getSessionFactory().openSession()) {
            try {
                session.beginTransaction();

                Libro libro = new Libro();
                libro.setTitulo("Hibernate en escena");
                libro.setAnyoPublicacion(2024);

                Capitulo c = new Capitulo();
                c.setTitulo("Introduccion a Hibernate");
                c.setNumero(1);
                c.setLibro(libro);
                libro.getCapitulos().add(c);
                session.persist(libro);

                libro.getCapitulos().remove(c);

                //borrar el libro con el id 1
                //Libro l1 = session.get(Libro.class, 1L);
                //session.remove(l1);
                //session.persist(c);
                session.getTransaction().commit(); //CERRADA O COMPLETADA
            } catch (PersistenceException e) {
                if(session.getTransaction() != null) {
                    session.getTransaction().rollback();
                }
            }
        }
    }
}
