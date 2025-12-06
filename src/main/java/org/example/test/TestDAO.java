package org.example.test;

import org.example.service.BibliotecaService;

public class TestDAO {
    public static void main(String[] args) {
        BibliotecaService service = new BibliotecaService();
        service.validatePaginasLibro(1L);
    }
}
