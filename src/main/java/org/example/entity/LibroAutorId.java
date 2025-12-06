package org.example.entity;

import jakarta.persistence.Column;
import jakarta.persistence.Embeddable;

import java.util.Objects;
import java.util.StringJoiner;

//clase que contiene las claves primaria compuesta
@Embeddable
public class LibroAutorId {

    @Column(name = "libro_id")
    private Long libroId;
    @Column(name = "autor_id")
    private Long autorId;

    public LibroAutorId(Long libroId, Long autorId) {
        this.libroId = libroId;
        this.autorId = autorId;
    }

    public LibroAutorId() {

    }

    public Long getLibroId() {
        return libroId;
    }

    public void setLibroId(Long libroId) {
        this.libroId = libroId;
    }

    public Long getAutorId() {
        return autorId;
    }

    public void setAutorId(Long autorId) {
        this.autorId = autorId;
    }

    @Override
    public boolean equals(Object o) {
        if (o == null || getClass() != o.getClass()) return false;
        LibroAutorId that = (LibroAutorId) o;
        return Objects.equals(getLibroId(), that.libroId) && Objects.equals(getAutorId(), that.autorId);
    }

    @Override
    public int hashCode() {
        return Objects.hash(getLibroId(), getAutorId());
    }

    @Override
    public String toString() {
        return new StringJoiner(", ", LibroAutorId.class.getSimpleName() + "[", "]")
                .add("libroId=" + libroId)
                .add("autorId=" + autorId)
                .toString();
    }
}
