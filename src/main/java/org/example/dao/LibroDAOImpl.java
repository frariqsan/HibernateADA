package org.example.dao;

import jakarta.persistence.PersistenceException;
import org.example.entity.Libro;
import org.example.util.HibernateUtil;
import org.hibernate.Session;
import org.hibernate.Transaction;

import java.util.Optional;

public class LibroDAOImpl extends GenericDAOImpl<Libro> implements LibroDAO{

    public LibroDAOImpl() {
        super(Libro.class);
    }

    @Override
    public Libro findByTitulo(String titulo) {
        return null;
    }
}
