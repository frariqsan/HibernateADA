package org.example.entity;

import jakarta.persistence.*;

import java.util.HashSet;
import java.util.Set;

@Entity
@Table(name = "tema")
public class Tema {

   @Id
   @GeneratedValue(strategy = GenerationType.IDENTITY)
   private Long id;

   @Column(nullable = false)
   private String nombre;

   //ES OPCIONAL
   @ManyToMany(mappedBy = "temas")
   private Set<Libro> libros = new HashSet<>();


   public Long getId() {
       return id;
   }

   public void setId(Long id) {
       this.id = id;
   }

   public String getNombre() {
       return nombre;

   }

   public void setNombre(String nombre) {
       this.nombre = nombre;
   }
}
