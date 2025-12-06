package org.example.entity;

import jakarta.persistence.*;

import java.util.StringJoiner;

@Entity
@Table(name = "detalle_libro")
public class DetalleLibro {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false, name= "numero_paginas")
    private int numeroPaginas;

    @Column(nullable = false)
    private String resumen;

    @OneToOne
    @JoinColumn(name = "libro_id", nullable = false, unique = true)
    private Libro libro;

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public int getNumeroPaginas() {
        return numeroPaginas;
    }

    public void setNumeroPaginas(int numeroPaginas) {
        this.numeroPaginas = numeroPaginas;
    }

    public String getResumen() {
        return resumen;
    }

    public void setResumen(String resumen) {
        this.resumen = resumen;
    }

    public Libro getLibro() {
        return libro;
    }

    public void setLibro(Libro libro) {
        this.libro = libro;
    }

    @Override
    public String toString() {
        return new StringJoiner(", ", DetalleLibro.class.getSimpleName() + "[", "]")
                .add("id=" + id)
                .add("numeroPaginas=" + numeroPaginas)
                .add("resumen='" + resumen + "'")
                .toString();
    }
}
