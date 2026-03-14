package Clases;

import Modelos.Pelicula;
import com.google.gson.Gson;

import javax.swing.*;
import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;
import java.time.Duration;

public class ClasePost {
    public void create(Pelicula nuevaPelicula) {
        Gson gson = new Gson();
        String json = gson.toJson(nuevaPelicula);

        HttpClient client = HttpClient.newBuilder()
                .connectTimeout(Duration.ofSeconds(10))
                .build();

        HttpRequest query = HttpRequest.newBuilder()
                .uri(URI.create(ConexionAPI.getBaseUrl()))
                .header("Content-Type", "application/json")
                .POST(HttpRequest.BodyPublishers.ofString(json))
                .build();

        try {
            HttpResponse<String> respuesta = client.send(query, HttpResponse.BodyHandlers.ofString());

            if(respuesta.statusCode() == 201 || respuesta.statusCode() == 200) {
                System.out.println("Se añadio la pelicula.");
                JOptionPane.showMessageDialog(null, "Se añadio la pelicula con exito.", "Hecho", JOptionPane.INFORMATION_MESSAGE);
            }
            else {
                System.out.println("Error: " + respuesta.statusCode() + ". " + respuesta.body());
                JOptionPane.showMessageDialog(null, "Error al añadir la pelicula.", "Error", JOptionPane.ERROR_MESSAGE);
            }
        }
        catch(Exception e) {
            e.printStackTrace();
            JOptionPane.showMessageDialog(null, "Error al añadir la pelicula.", "Error", JOptionPane.ERROR_MESSAGE);
        }
    }
}