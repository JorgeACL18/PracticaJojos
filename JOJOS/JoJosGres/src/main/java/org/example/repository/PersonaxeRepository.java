package org.example.repository;


import org.example.model.Personaxes;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.Optional;

public interface PersonaxeRepository  extends JpaRepository<Personaxes, Long> {

    Optional<List<Personaxes>> findByNome(String nome);
    void deleteByNome(String nome);

}
