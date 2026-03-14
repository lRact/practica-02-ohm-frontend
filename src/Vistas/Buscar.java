package Vistas;

import Clases.ListaPeliculas;
import Clases.Navegacion;
import Clases.ClaseGet;
import Modelos.Pelicula;

import javax.swing.*;
import java.awt.*;
import java.util.List;

public class Buscar {
    private JPanel pnlGet;
    private JButton btnGetAll;
    private JButton btnGetById;
    private JButton btnVolver;
    private JTable tblQuery;

    private ListaPeliculas modelo;
    private ClaseGet datos;


    public Buscar(Navegacion nav) {
        btnGetAll.addActionListener(e -> {
            datos = new ClaseGet();
            List<Pelicula> get = datos.getAll();
            modelo = new ListaPeliculas(get);
            tblQuery.setModel(modelo);
        });

        btnGetById.addActionListener(e -> {
            JPanel panel = new JPanel();
            panel.setLayout(new GridLayout(1, 2, 5, 5));

            JLabel lblId = new JLabel("ID de la película:");
            JTextField txtId = new JTextField();

            panel.add(lblId);
            panel.add(txtId);

            int search = JOptionPane.showConfirmDialog(
                    null,
                    panel,
                    "Buscar película por ID",
                    JOptionPane.OK_CANCEL_OPTION,
                    JOptionPane.PLAIN_MESSAGE
            );

            if(search == JOptionPane.OK_OPTION) {
                datos = new ClaseGet();
                Pelicula get = datos.getById(Integer.parseInt(txtId.getText()));
                modelo = new ListaPeliculas(List.of(get));
                tblQuery.setModel(modelo);
            }
        });

        btnVolver.addActionListener(e -> {
            nav.Inicio();
        });
    }

    public JPanel getPnlGet() {
        return pnlGet;
    }

    public JTable getTblQuery() {
        return tblQuery;
    }
}
