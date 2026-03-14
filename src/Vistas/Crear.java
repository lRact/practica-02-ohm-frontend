package Vistas;

import Clases.ClasePost;
import Clases.Navegacion;
import Modelos.Pelicula;

import javax.swing.*;
import java.awt.*;

public class Crear {
    private JPanel pnlPost;
    private JTextField txtTitulo;
    private JTextField txtGenero;
    private JTextField txtDuracion;
    private JTextField txtYear;
    private JButton btnVolver;
    private JButton btnPost;

    public Crear(Navegacion nav) {
        btnVolver.addActionListener(e -> {
            nav.Inicio();
        });

        btnPost.addActionListener(e -> {
            btnPost.setEnabled(false);
            btnPost.setText("Añadiendo...");

            Pelicula nuevaPelicula = new Pelicula();
            ClasePost clasePost = new ClasePost();

            try {
                nuevaPelicula.setTitulo(txtTitulo.getText());
                nuevaPelicula.setGenero(txtGenero.getText());
                nuevaPelicula.setDuracion(Integer.parseInt(txtDuracion.getText()));
                nuevaPelicula.setYear(Integer.parseInt(txtYear.getText()));

                clasePost.create(nuevaPelicula);
            }
            catch(Exception err) {
                err.printStackTrace();
                JOptionPane.showMessageDialog(null, "Error al añadir la pelicula.\nAsegurate de añadir datos validos.", "Error", JOptionPane.ERROR_MESSAGE);
            }

            btnPost.setEnabled(true);
            btnPost.setText("Añadir");
        });
    }

    public JPanel getPnlPost() {
        return pnlPost;
    }
}
