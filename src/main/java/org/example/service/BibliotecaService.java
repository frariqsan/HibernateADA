package org.example.service;

import org.example.dao.CapituloDAO;
import org.example.dao.CapituloDAOImpl;
import org.example.dao.LibroDAO;
import org.example.dao.LibroDAOImpl;
import org.example.entity.Capitulo;
import org.example.entity.Libro;

import java.util.List;
import java.util.Optional;

public class BibliotecaService {
    private final LibroDAO libroDao;
    private final CapituloDAO capituloDAO;

    public BibliotecaService() {
        this.libroDao = new LibroDAOImpl();
        this.capituloDAO = new CapituloDAOImpl();
    }

    public boolean validatePaginasLibro(Long libroId){
        Optional<Libro> libroO = libroDao.findById(libroId);
        if(libroO.isPresent()){
            if(libroO.get().getDetalleLibro() != null){
                List<Capitulo> capis = capituloDAO.findByLibroId(libroO.get().getId());
                int numPagT = libroO.get().getDetalleLibro().getNumeroPaginas();
                int t = 0;
                for (Capitulo capi : capis){
                    t += capi.getNumeroPaginas();
                }
                return (numPagT == t);
            }

            System.out.println(libroO.get().getDetalleLibro().getNumeroPaginas());
        }
        return false;
    }
}
