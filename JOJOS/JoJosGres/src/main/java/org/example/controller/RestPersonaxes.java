package org.example.controller;

import org.example.model.Saga;
import org.example.model.Personaxes;
import org.example.service.SagaService;
import org.example.service.PersonaxeService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping(RestPersonaxes.MAPPING)
public class RestPersonaxes {

    public static final String MAPPING = "/postgres/personaxes";

    @Autowired
    private SagaService sagaService;
    @Autowired
    private PersonaxeService personaxeService;


    @GetMapping
    public List<Personaxes> getAll() {
        return personaxeService.findAll();
    }

    @GetMapping("/{id}")
    public ResponseEntity<Personaxes> getById(@PathVariable Long id) {
        return personaxeService.findById(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    @PostMapping
    public ResponseEntity<Personaxes> create(@RequestBody Personaxes personaxes) {
        if (personaxes.getSaga() != null && personaxes.getSaga().getId() != null) {
            Saga eq = sagaService.findById(personaxes.getSaga().getId())
                    .orElse(null);
            if (eq == null) {
                return ResponseEntity.badRequest().build();
            }
            personaxes.setSaga(eq);
        }
        Personaxes gardado = personaxeService.save(personaxes);
        return ResponseEntity.ok(gardado);
    }
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable Long id) {
        if (!personaxeService.existsById(id)) {
            return ResponseEntity.notFound().build();
        }
        personaxeService.deleteById(id);
        return ResponseEntity.noContent().build();
    }
}