package org.example.test;

import org.example.entity.Autor;
import org.example.util.HibernateUtil;
import org.hibernate.HibernateException;
import org.hibernate.Session;
import org.hibernate.query.NativeQuery;

public class TestQueryNativa {
    public static void main(String[] args) {
        try(Session session = HibernateUtil.getSessionFactory().openSession()){
            try{
                NativeQuery<Autor> nativeQuery =
                        session.createNativeQuery("SELECT * FROM autor a WHERE a.nombre like ?1", Autor.class);
                nativeQuery.setParameter(1, "A%");
                System.out.println(nativeQuery.getResultList());
            }catch (HibernateException e){

            }
        }
    }
}
