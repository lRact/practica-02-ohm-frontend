package Vistas;

import javax.swing.*;
import java.awt.*;

public class Inicio extends JFrame {
    private CardLayout cardLayout;
    private JPanel pnlRoot;
    private JPanel pnlPantallas;
    private JPanel pnlMenu;
    private JLabel lblTitulo;
    private JButton btnGet;
    private JButton btnPost;
    private JButton btnPut;
    private JButton btnDelete;
    private JButton btnSalir;

    public Inicio() {
        setTitle("Administración de películas");
        setSize(720, 480);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);

        Buscar formBuscar = new Buscar(() -> {
            cardLayout.show(pnlPantallas, "CARD_MENU");
        });

        Crear formCrear = new Crear(() -> {
            cardLayout.show(pnlPantallas, "CARD_MENU");
        });

        Actualizar formActualizar = new Actualizar(() -> {
            cardLayout.show(pnlPantallas, "CARD_MENU");
        });

        Eliminar formEliminar = new Eliminar(() -> {
            cardLayout.show(pnlPantallas, "CARD_MENU");
        });

        cardLayout = (CardLayout) pnlPantallas.getLayout();

        pnlPantallas.add(pnlMenu, "CARD_MENU");
        pnlPantallas.add(formBuscar.getPnlGet(), "CARD_BUSCAR");
        pnlPantallas.add(formCrear.getPnlPost(), "CARD_CREAR");
        pnlPantallas.add(formActualizar.getPnlPut(), "CARD_ACTUALIZAR");
        pnlPantallas.add(formEliminar.getPnlDelete(), "CARD_ELIMINAR");

        btnGet.addActionListener(e -> {
            cardLayout.show(pnlPantallas, "CARD_BUSCAR");
        });

        btnPost.addActionListener(e -> {
            cardLayout.show(pnlPantallas, "CARD_CREAR");
        });

        btnPut.addActionListener(e -> {
            cardLayout.show(pnlPantallas, "CARD_ACTUALIZAR");
        });

        btnDelete.addActionListener(e -> {
            cardLayout.show(pnlPantallas, "CARD_ELIMINAR");
        });

        btnSalir.addActionListener(e -> {
            System.exit(0);
        });

        setContentPane(pnlRoot);
    }
}
