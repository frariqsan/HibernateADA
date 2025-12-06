package org.example.entity;

import jakarta.persistence.*;

import java.util.HashSet;
import java.util.Set;
import java.util.StringJoiner;

@Entity
@Table(name = "libro")
public class Libro {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false)
    private String titulo;

    @Column(name = "anyo_publicacion")
    private int anyoPublicacion;

    //OPCIONAL, SOLO SI LO NECESITO
    @OneToMany(mappedBy = "libro", cascade = {CascadeType.PERSIST, CascadeType.REMOVE}, orphanRemoval = true)
    private Set<Capitulo> capitulos = new HashSet<>();

    @OneToOne(mappedBy = "libro", orphanRemoval = true, fetch = FetchType.LAZY)
    private DetalleLibro detalleLibro;

    @OneToMany(mappedBy = "libro") //es el nombre que le pongo al objeto, es opcional
    private Set<LibroAutor> autores = new HashSet<>();
    @OneToMany(mappedBy = "libro", orphanRemoval = true, cascade = CascadeType.REMOVE)
    private Set<Resenya> resenyas = new HashSet<>();

    public Set<Resenya> getResenyas() {
        return resenyas;
    }

    public void setResenyas(Set<Resenya> resenyas) {
        this.resenyas = resenyas;
    }

    @ManyToMany
    @JoinTable(
        name = "tema_has_libro",
        joinColumns = @JoinColumn(name = "libro_id"),
        inverseJoinColumns = @JoinColumn(name = "tema_id")
    )
    private Set<Tema> temas = new HashSet<>();

    public DetalleLibro getDetalleLibro() {
        return detalleLibro;
    }

    public void setDetalleLibro(DetalleLibro detalleLibro) {
        this.detalleLibro = detalleLibro;
    }

    public Set<LibroAutor> getAutores() {
        return autores;
    }

    public void setAutores(Set<LibroAutor> autores) {
        this.autores = autores;
    }

    public Set<Tema> getTemas() {
        return temas;
    }

    public void setTemas(Set<Tema> temas) {
        this.temas = temas;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getTitulo() {
        return titulo;
    }

    public void setTitulo(String titulo) {
        this.titulo = titulo;
    }

    public int getAnyoPublicacion() {
        return anyoPublicacion;
    }

    public void setAnyoPublicacion(int anyoPublicacion) {
        this.anyoPublicacion = anyoPublicacion;
    }

    public Set<Capitulo> getCapitulos() {
        return capitulos;
    }

    public void setCapitulos(Set<Capitulo> capitulos) {
        this.capitulos = capitulos;
    }

    @Override
    public String toString() {
        return new StringJoiner(", ", Libro.class.getSimpleName() + "[", "]")
                .add("detalleLibro=" + detalleLibro)
                .add("capitulos=" + capitulos)
                .add("anyoPublicacion=" + anyoPublicacion)
                .add("titulo='" + titulo + "'")
                .add("id=" + id)
                .add("resenyas=" + resenyas)
                .add("temas=" + temas)
                .toString();
    }
}
