package org.example.service;

import org.example.model.Personaxes;
import org.example.repository.PersonaxeRepository;
import org.springframework.stereotype.Service;
import org.springframework.beans.factory.annotation.Autowired;

import java.util.List;
import java.util.Optional;

@Service
public class PersonaxeService {

    @Autowired
    private PersonaxeRepository personaxeRepository;

    public List<Personaxes> findAll() {
        return personaxeRepository.findAll();
    }

    public Optional<Personaxes> findById(Long id) {
        return personaxeRepository.findById(id);
    }

    public Personaxes save(Personaxes personaxes) {
        return personaxeRepository.save(personaxes);
    }

    public boolean existsById(Long id) {
        return personaxeRepository.existsById(id);
    }

    public void deleteById(Long id) {
        personaxeRepository.deleteById(id);
    }
}
