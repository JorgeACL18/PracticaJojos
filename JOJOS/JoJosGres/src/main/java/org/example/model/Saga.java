package org.example.model;

import com.fasterxml.jackson.annotation.JsonManagedReference;
import jakarta.persistence.*;

import java.util.List;

@Entity
@Table(name = "sagas")
public class Saga {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "idsaga")
    private Long idsaga;

    @Column(name = "titulo")
    private String titulo;

    @Column(name = "parte")
    private int parte;

    @Column(name = "anoinicio")
    private int anoinicio;

    @Column(name = "ambientacion")
    private String ambientacion;

    @OneToMany(mappedBy = "saga", fetch = FetchType.EAGER, cascade = CascadeType.ALL)
    @JsonManagedReference
    private List<Personaxes> personaxes;

    public Saga() {}
    public Saga(Long idsaga, String titulo, int parte, int anoinicio, String ambientacion) {
        this.idsaga = idsaga;
        this.titulo = titulo;
        this.parte = parte;
        this.anoinicio = anoinicio;
        this.ambientacion = ambientacion;
    }

    public Long getId() {
        return idsaga;
    }

    public void setId(Long idsaga) {
        this.idsaga = idsaga;
    }

    public String getTitulo() {
        return titulo;
    }

    public int getParte() {
        return parte;
    }

    public void setParte(int parte) {
        this.parte = parte;
    }

    public void setTitulo(String titulo) {
        this.titulo= titulo;
    }

    public String getAmbientacion() {
        return ambientacion;
    }

    public void setAmbientacion(String ambientacion) {
        this.ambientacion = ambientacion;
    }

    public int getAnoinicio() {
        return anoinicio;
    }

    public void setAnoinicio(int anoinicio) {
        this.anoinicio = anoinicio;
    }

    public List<Personaxes> getPersonaxes() {
        return personaxes;
    }

    public void setPersonaxes(List<Personaxes> personaxes) {
        this.personaxes = personaxes;
    }
}
