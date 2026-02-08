package org.example.model;

public class Personaxes {
    private Long idpersonaxe;
    private String nome;
    private String stand;
    public Saga saga;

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
