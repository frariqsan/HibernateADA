package org.example.test;


import jakarta.persistence.PersistenceException;
import org.example.entity.Autor;
import org.example.entity.Libro;
import org.example.entity.LibroAutor;
import org.example.entity.LibroAutorId;
import org.example.util.HibernateUtil;
import org.hibernate.Session;
import org.hibernate.Transaction;

public class TestLibroAutor {
    public static void main(String[] args) {
        try(Session session = HibernateUtil.getSessionFactory().openSession()){
            Transaction tx = null;
            try{
                tx = session.beginTransaction();

                Libro l = new Libro();
                Libro l2 = session.get(Libro.class,11L);

                l.setTitulo("Java Guide");
                l.setAnyoPublicacion(2000);
                session.persist(l);

                Autor autor = new Autor();
                autor.setNombre("Patricia");
                session.persist(autor);

                LibroAutor libroAutor = new LibroAutor();
                libroAutor.setId(new LibroAutorId(l.getId(),autor.getId()));
                libroAutor.setRol("co-escritor");
                libroAutor.setAutor(autor);
                libroAutor.setLibro(l);
                session.persist(libroAutor);

                tx.commit();
                
            } catch (PersistenceException ex){
                if(tx != null){
                    tx.rollback();
                }
                ex.printStackTrace();
            }
        }
    }
}
