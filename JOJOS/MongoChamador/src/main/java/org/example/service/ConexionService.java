package org.example.service;

import org.example.model.*;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.core.ParameterizedTypeReference;
import org.springframework.http.*;
import org.springframework.stereotype.Service;
import org.springframework.web.client.HttpClientErrorException;
import org.springframework.web.client.RestTemplate;

import java.util.Collections;
import java.util.List;

@Service
public class ConexionService {

    @Autowired
    private RestTemplate restTemplate;

    private static final String URLSagas = "https://localhost:8080/postgres/sagas";
    private static final String URLPer = "https://localhost:8080/postgres/personaxes";

    // ========== SAGAS ==========
    public List<Saga> getSagasTitulo() {
        try {
            String url = URLSagas;
            ResponseEntity<List<Saga>> response = restTemplate.exchange(
                    url, HttpMethod.GET, null,
                    new ParameterizedTypeReference<List<Saga>>() {}
            );
            return response.getBody() != null ? response.getBody() : Collections.emptyList();
        } catch (HttpClientErrorException e) {
            System.out.println("Error al obtener la saga por título: " + e.getMessage());
            return Collections.emptyList();
        }
    }

    public Saga getSagasID(Long id) {
        try {
            String url = URLSagas + " / " + id;
            ResponseEntity<Saga> response = restTemplate.exchange(
                    url, HttpMethod.GET, null,
                    Saga.class
            );
            return response.getBody();
        } catch (HttpClientErrorException e) {
            System.out.println("Error al obtener la saga por id: " + e.getMessage());
            return null;
        }
    }

    public Saga crearSaga(Saga saga) {
        try {
            String url = URLSagas;
            HttpHeaders headers = new HttpHeaders();
            headers.setContentType(MediaType.APPLICATION_JSON);
            HttpEntity<Saga> request = new HttpEntity<>(saga, headers);

            ResponseEntity<Saga> response = restTemplate.exchange(
                    url, HttpMethod.POST, null,
                    Saga.class
            );
            return response.getBody();
        } catch (HttpClientErrorException e) {
            System.out.println("Error al crear la saga: " + e.getMessage());
            return null;
        }
    }

    public Saga actualizarSaga(Long id, Saga saga) {
        try {
            String url = URLSagas;
            HttpHeaders headers = new HttpHeaders();
            headers.setContentType(MediaType.APPLICATION_JSON);
            HttpEntity<Saga> request = new HttpEntity<>(saga, headers);

            ResponseEntity<Saga> response = restTemplate.exchange(
                    url, HttpMethod.PUT, request, Saga.class
            );
            return response.getBody();
        } catch (HttpClientErrorException e) {
            System.out.println("Error al actualizar la saga: " + e.getMessage());
            return null;
        }
    }

    public boolean deleteSaga(Long id) {
        try {
            String url = URLSagas + " / " + id;
            restTemplate.exchange(url, HttpMethod.DELETE, null, Void.class);
            return true;
        } catch (HttpClientErrorException e) {
            System.out.println("Error al borrar el saga: " + e.getMessage());
            return false;
        }
    }

    // ========== PERSONAXES ==========
    public List<Personaxes> getPersonaxesTitulo() {
        try {
            String url = URLPer;
            ResponseEntity<List<Personaxes>> response = restTemplate.exchange(
                    url, HttpMethod.GET, null,
                    new ParameterizedTypeReference<List<Personaxes>>() {}
            );
            return response.getBody() != null ? response.getBody() : Collections.emptyList();
        } catch (HttpClientErrorException e) {
            System.out.println("Error al obtener la saga por título: " + e.getMessage());
            return Collections.emptyList();
        }
    }

    public Personaxes getPersonaxesID(Long id) {
        try {
            String url = URLPer + " / " + id;
            ResponseEntity<Personaxes> response = restTemplate.exchange(
                    url, HttpMethod.GET, null,
                    Personaxes.class
            );
            return response.getBody();
        } catch (HttpClientErrorException e) {
            System.out.println("Error al obtener la saga por id: " + e.getMessage());
            return null;
        }
    }

    public Personaxes crearPersonaxesSaga(Personaxes saga) {
        try {
            String url = URLPer;
            HttpHeaders headers = new HttpHeaders();
            headers.setContentType(MediaType.APPLICATION_JSON);
            HttpEntity<Personaxes> request = new HttpEntity<>(saga, headers);

            ResponseEntity<Personaxes> response = restTemplate.exchange(
                    url, HttpMethod.POST, null,
                    Personaxes.class
            );
            return response.getBody();
        } catch (HttpClientErrorException e) {
            System.out.println("Error al crear la saga: " + e.getMessage());
            return null;
        }
    }

    public Personaxes actualizarPersonaxesSaga(Long id, Personaxes saga) {
        try {
            String url = URLPer;
            HttpHeaders headers = new HttpHeaders();
            headers.setContentType(MediaType.APPLICATION_JSON);
            HttpEntity<Personaxes> request = new HttpEntity<>(saga, headers);

            ResponseEntity<Personaxes> response = restTemplate.exchange(
                    url, HttpMethod.PUT, request, Personaxes.class
            );
            return response.getBody();
        } catch (HttpClientErrorException e) {
            System.out.println("Error al actualizar la saga: " + e.getMessage());
            return null;
        }
    }

    public boolean deletePersonaxes(Long id) {
        try {
            String url = URLPer + " / " + id;
            restTemplate.exchange(url, HttpMethod.DELETE, null, Void.class);
            return true;
        } catch (HttpClientErrorException e) {
            System.out.println("Error al borrar el saga: " + e.getMessage());
            return false;
        }
    }
}
