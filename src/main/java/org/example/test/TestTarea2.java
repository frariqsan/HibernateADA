package org.example.test;

import jakarta.persistence.criteria.CriteriaBuilder;
import jakarta.persistence.criteria.CriteriaQuery;
import jakarta.persistence.criteria.Root;
import org.example.dto.TituloResumenDTO;
import org.example.entity.Libro;
import org.example.util.HibernateUtil;
import org.hibernate.HibernateException;
import org.hibernate.Session;

public class TestTarea2 {
    public static void main(String[] args) {
        try(Session session = HibernateUtil.getSessionFactory().openSession()){
            try{
                //Imprime todos los libros publicados después del año 2020.
                CriteriaBuilder builder = session.getCriteriaBuilder();
                CriteriaQuery<TituloResumenDTO> criteriaLibro = builder.createQuery(TituloResumenDTO.class);
                Root<TituloResumenDTO> rootLibro = criteriaLibro.from(TituloResumenDTO.class);



            }catch (HibernateException e){
                e.printStackTrace();
            }
        }
    }
}
