package org.example.model;

import jakarta.persistence.*;

@Entity
@Table(name = "personaxes")
public class Personaxes {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "idpersonaxe")
    private Long idpersonaxe;

    @Column(name = "nome")
    private String nome;

    @Column(name = "stand")
    private String stand;

    @ManyToOne
    @JoinColumn(name = "idsaga")
    public Saga saga;

    public Personaxes() {}
    public Personaxes(Long idpersonaxe, String nome, String stand, Saga saga) {
        this.idpersonaxe = idpersonaxe;
        this.nome = nome;
        this.stand = stand;
        this.saga = saga;
    }

    public Long getId() {
        return idpersonaxe;
    }
    public void setId(Long idpersonaxe) {
        this.idpersonaxe = idpersonaxe;
    }

    public String getNome() {
        return nome;
    }
    public void setNome(String nome) {
        this.nome = nome;
    }

    public String getStand() {
        return stand;
    }
    public void setStand(String stand) {
        this.stand = stand;
    }

    public Saga getSaga() {
        return saga;
    }
    public void setSaga(Saga saga) {
        this.saga = saga;
    }
}
