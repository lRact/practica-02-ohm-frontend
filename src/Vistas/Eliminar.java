package Vistas;

import Clases.ClaseDelete;
import Clases.Navegacion;

import javax.swing.*;

public class Eliminar {
    private JPanel pnlDelete;
    private JTextField txtId;
    private JButton btnDelete;
    private JButton btnVolver;

    public Eliminar(Navegacion nav) {
        btnVolver.addActionListener(e -> {
            nav.Inicio();
        });

        btnDelete.addActionListener(e -> {
            btnDelete.setEnabled(false);
            btnDelete.setText("Eliminando...");

            ClaseDelete claseDelete = new ClaseDelete();

            int confirm = JOptionPane.showConfirmDialog(
                    null,
                    "¿Seguro que quieres eliminar la película con ID " + txtId.getText() + "?\nEsta acción es irreversible.",
                    "Confirmar",
                    JOptionPane.YES_NO_OPTION,
                    JOptionPane.WARNING_MESSAGE
            );

            if(confirm == JOptionPane.YES_OPTION) {
                try {
                    claseDelete.delete(Integer.parseInt(txtId.getText()));
                }
                catch(Exception err) {
                    err.printStackTrace();
                    JOptionPane.showMessageDialog(null, "Error al eliminar la pelicula.\nAsegurate de ingresar un ID valido.", "Error", JOptionPane.ERROR_MESSAGE);
                }
            }

            btnDelete.setEnabled(true);
            btnDelete.setText("Eliminar");
        });
    }

    public JPanel getPnlDelete() {
        return pnlDelete;
    }
}