package Clases;

import javax.swing.*;
import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;
import java.time.Duration;

public class ClaseDelete {
    public void delete(int id) {
        HttpClient client = HttpClient.newBuilder()
                .connectTimeout(Duration.ofSeconds(10))
                .build();

        HttpRequest query = HttpRequest.newBuilder()
                .uri(URI.create(ConexionAPI.getBaseUrl() + id))
                .DELETE()
                .build();

        try {
            HttpResponse<String> respuesta = client.send(query, HttpResponse.BodyHandlers.ofString());

            if(respuesta.statusCode() == 200 || respuesta.statusCode() == 204) {
                System.out.println("Se eliminó la película con éxito. Tschüss!!");
                JOptionPane.showMessageDialog(null, "Se eliminó la película con exito.", "Hecho", JOptionPane.INFORMATION_MESSAGE);
            }
            else {
                System.out.println("Error: " + respuesta.statusCode() + ". " + respuesta.body());
                JOptionPane.showMessageDialog(null, "Error al eliminar la pelicula.", "Error", JOptionPane.ERROR_MESSAGE);
            }
        }
        catch(Exception e) {
            e.printStackTrace();
            JOptionPane.showMessageDialog(null, "Error al eliminar la pelicula.", "Error", JOptionPane.ERROR_MESSAGE);
        }
    }
}
