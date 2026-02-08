package org.example.service;

import com.google.gson.Gson;
import com.google.gson.GsonBuilder;
import org.example.model.*;
import org.example.repository.*;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.*;
import org.springframework.stereotype.Service;

import java.io.FileWriter;
import java.io.IOException;
import java.util.List;

@Service
public class SagaService {

    private final SagaRepository sagaRepo;

    @Autowired
    public SagaService(SagaRepository sagaRepo) {
        this.sagaRepo = sagaRepo;
    }

    public Saga guardarEnMongo(Saga saga){
        return  sagaRepo.save(saga);
    }

    public void exportarJson(){
        List<Saga> lista = sagaRepo.findAll();
        Gson gson = new GsonBuilder().setPrettyPrinting().create();
        String nombreArchivo = "mongo.json";
        try(FileWriter escritor = new FileWriter(nombreArchivo)){
            gson.toJson(lista,escritor);
            System.out.println("JSON GENERADO");
        } catch (IOException e) {
            System.out.println("ERROR EXPORTANDO");;
        }
    }

    public void borrarTodo(){
        sagaRepo.deleteAll();
    }
}
