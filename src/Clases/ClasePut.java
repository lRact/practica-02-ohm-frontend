package Clases;

import Modelos.Pelicula;
import com.google.gson.Gson;

import javax.swing.*;
import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;
import java.time.Duration;

public class ClasePut {
    public void update(int id, Pelicula actualizarPelicula) {
        Gson gson = new Gson();
        String json = gson.toJson(actualizarPelicula);

        HttpClient client = HttpClient.newBuilder()
                .connectTimeout(Duration.ofSeconds(10))
                .build();

        HttpRequest query = HttpRequest.newBuilder()
                .uri(URI.create(ConexionAPI.getBaseUrl() + id))
                .header("Content-Type", "application/json")
                .PUT(HttpRequest.BodyPublishers.ofString(json))
                .build();

        try {
            HttpResponse<String> respuesta = client.send(query, HttpResponse.BodyHandlers.ofString());

            if(respuesta.statusCode() == 200) {
                System.out.println("Se actualizó la película.");
                JOptionPane.showMessageDialog(null, "Se actualizó la película con exito.", "Hecho", JOptionPane.INFORMATION_MESSAGE);
            }
            else {
                System.out.println("Error: " + respuesta.statusCode() + ". " + respuesta.body());
                JOptionPane.showMessageDialog(null, "Error al actualizar la pelicula.", "Error", JOptionPane.ERROR_MESSAGE);
            }
        }
        catch(Exception e) {
            e.printStackTrace();
            JOptionPane.showMessageDialog(null, "Error al actualizar la pelicula.", "Error", JOptionPane.ERROR_MESSAGE);
        }
    }
}
