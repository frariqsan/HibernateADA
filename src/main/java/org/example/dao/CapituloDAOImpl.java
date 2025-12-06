package org.example.dao;

import org.example.entity.Capitulo;

import java.util.List;


public class CapituloDAOImpl extends GenericDAOImpl<Capitulo> implements CapituloDAO {

    public CapituloDAOImpl() {
        super(Capitulo.class);
    }

    @Override
    public List<Capitulo> findByLibroId(Long id) {
        return List.of();
    }
}
