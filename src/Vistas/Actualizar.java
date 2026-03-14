package Vistas;

import Clases.ClasePut;
import Clases.Navegacion;
import Modelos.Pelicula;

import javax.swing.*;

public class Actualizar {
    private JPanel pnlPut;
    private JTextField txtTitulo;
    private JTextField txtGenero;
    private JTextField txtDuracion;
    private JTextField txtYear;
    private JTextField txtId;
    private JButton btnVolver;
    private JButton btnPut;

    public Actualizar(Navegacion nav) {
        btnVolver.addActionListener(e -> {
            nav.Inicio();
        });

        btnPut.addActionListener(e -> {
            btnPut.setEnabled(false);
            btnPut.setText("Actualizando...");

            Pelicula actualizarPelicula = new Pelicula();
            ClasePut clasePut = new ClasePut();

            try {
                actualizarPelicula.setTitulo(txtTitulo.getText());
                actualizarPelicula.setGenero(txtGenero.getText());
                actualizarPelicula.setDuracion(Integer.parseInt(txtDuracion.getText()));
                actualizarPelicula.setYear(Integer.parseInt(txtYear.getText()));

                clasePut.update(Integer.parseInt(txtId.getText()), actualizarPelicula);
            }
            catch(Exception err) {
                err.printStackTrace();
                JOptionPane.showMessageDialog(null, "Error al actualizar la pelicula", "Error", JOptionPane.ERROR_MESSAGE);
            }

            btnPut.setEnabled(true);
            btnPut.setText("Actualizar");
        });
    }

    public JPanel getPnlPut() {
        return pnlPut;
    }
}
