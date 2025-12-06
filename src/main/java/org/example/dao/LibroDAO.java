package org.example.dao;

import org.example.entity.Libro;


public interface LibroDAO extends GenericDAO<Libro> {
    Libro findByTitulo(String titulo);

}
