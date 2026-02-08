package org.example;

import org.example.model.*;
import org.example.service.*;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.Arrays;

@Service
public class Secuencia {

    private final ConexionService conS;
    private final SagaService sagaS;

    @Autowired
    public Secuencia (ConexionService conS, SagaService sagaS) {
        this.conS = conS;
        this.sagaS = sagaS;
    }

    public void executar() {

    }

    public void crearDatos () {
        System.out.println("Creando Datos 'Personaxes Principais'");
        Personaxes REQUIEM = new Personaxes();
        REQUIEM.setNome("Giorno Giovanna");
        REQUIEM.setStand("Gold Experience");

        Personaxes cuatro = new Personaxes();
        cuatro.setNome("Guido Mista");
        cuatro.setStand("Sex Fingers");

        Personaxes fab = new Personaxes();
        fab.setNome("Bruno Bucciarati");
        fab.setStand("Sticky Fingers");

        System.out.println("Creando Datos 'Vento Aureo'");
        Saga va = new Saga();
        va.setTitulo("Vento Aureo");
        va.setParte(5);
        va.setAmbientacion("Italia");
        va.setAnoinicio(2001);
        va.setPersonaxes(Arrays.asList(REQUIEM, cuatro, fab));
    }

    public void leerDatos2(Long id) {
        System.out.println("Leyendo saga con id = 2");
        Saga saga = conS.getSagasID(id);
        if (id == 2) {
            System.out.println("La saga obtenida fue: " + id);
            Saga savedSaga = SagaService.guardarEnMongo()
        }

    }
}
