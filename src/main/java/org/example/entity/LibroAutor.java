package org.example.entity;

import jakarta.persistence.*;

import java.util.Objects;
import java.util.StringJoiner;

@Entity
@Table(name = "autor_has_libro")
public class LibroAutor {

    //se utiliza para definir una clave primaria compuesta
    @EmbeddedId
    private LibroAutorId id;

    @ManyToOne
    @MapsId("libroId")//
    @JoinColumn(name = "libro_id")
    private Libro libro;

    @ManyToOne
    @MapsId("autorId") //Este nombre debe coincidir con el nombre en LibroAutorId
    @JoinColumn(name = "autor_id")
    private Autor autor;

    @Column(nullable = false)
    private String rol;

    public LibroAutorId getId() {
        return id;
    }

    public void setId(LibroAutorId id) {
        this.id = id;
    }

    public Libro getLibro() {
        return libro;
    }

    public void setLibro(Libro libro) {
        this.libro = libro;
    }

    public Autor getAutor() {
        return autor;
    }

    public void setAutor(Autor autor) {
        this.autor = autor;
    }

    public String getRol() {
        return rol;
    }

    public void setRol(String rol) {
        this.rol = rol;
    }

    @Override
    public boolean equals(Object object) {
        if(this == object) return true;
        if (object == null || getClass() != object.getClass()) return false;
        LibroAutor that = (LibroAutor) object;
        return Objects.equals(getId(), that.getId());
    }

    @Override
    public int hashCode() {
        return Objects.hashCode(getId());
    }

    @Override
    public String toString() {
        return new StringJoiner(", ", LibroAutor.class.getSimpleName() + "[", "]")
                .add("id=" + id)
                .add("libro=" + libro)
                .add("autor=" + autor)
                .add("rol='" + rol + "'")
                .toString();
    }
}
