package Clases;

import Modelos.Pelicula;
import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;
import java.time.Duration;
import java.util.Arrays;
import java.util.List;
import com.google.gson.Gson;

public class ClaseGet {
    public List<Pelicula> getAll() {
        HttpClient client = HttpClient.newBuilder()
                .connectTimeout(Duration.ofSeconds(10))
                .build();

        HttpRequest query = HttpRequest.newBuilder()
                .uri(URI.create(ConexionAPI.getBaseUrl()))
                .GET()
                .build();

        try {
            HttpResponse<String> respuesta = client.send(query, HttpResponse.BodyHandlers.ofString());

            if(respuesta.statusCode() == 200) {
                System.out.println(respuesta.statusCode() + " OK");
                String json = respuesta.body();

                Gson gson = new Gson();

                Pelicula[] peliculas = gson.fromJson(json, Pelicula[].class);
                List<Pelicula> listaPeliculas = Arrays.asList(peliculas);

                System.out.println("Got " + listaPeliculas.size() + " items.");
                return listaPeliculas;
            }
            else {
                System.out.println("Error: " + respuesta.statusCode());
            }
        }
        catch (Exception e) {
            System.out.println("Error al conectar con la API en la dirección: " + ConexionAPI.getBaseUrl());
            e.printStackTrace();
        }

        return null;
    }

    public Pelicula getById(int id) {
        HttpClient client = HttpClient.newBuilder()
                .connectTimeout(Duration.ofSeconds(10))
                .build();

        HttpRequest query = HttpRequest.newBuilder()
                .uri(URI.create(ConexionAPI.getBaseUrl() + id))
                .GET()
                .build();

        try {
            HttpResponse<String> respuesta = client.send(query, HttpResponse.BodyHandlers.ofString());

            if (respuesta.statusCode() == 200) {
                System.out.println(respuesta.statusCode() + " OK");
                String json = respuesta.body();

                Gson gson = new Gson();

                Pelicula pelicula = gson.fromJson(json, Pelicula.class);

                System.out.println("Item found.");
                return pelicula;
            } else {
                System.out.println("Error: " + respuesta.statusCode());
            }
        }
        catch (Exception e) {
            System.out.println("Error al conectar con la API en la dirección: " + ConexionAPI.getBaseUrl());
            e.printStackTrace();
        }

        return null;
    }
}