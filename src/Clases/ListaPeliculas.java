package Clases;

import Modelos.Pelicula;

import javax.swing.table.AbstractTableModel;
import java.util.List;
import java.util.ArrayList;

public class ListaPeliculas extends AbstractTableModel {
    private List<Pelicula> peliculas;
    private final String[] col = {"ID", "Título", "Género", "Duración", "Año"};

    public ListaPeliculas(List<Pelicula> peliculas) {
        this.peliculas = (peliculas != null) ? peliculas : new ArrayList<>();
    }

    @Override
    public int getRowCount() {
        return peliculas.size();
    }

    @Override
    public int getColumnCount() {
        return col.length;
    }

    @Override
    public String getColumnName(int column) {
        return col[column];
    }

    @Override
    public Object getValueAt(int rowIndex, int columnIndex) {
        Pelicula pelicula = peliculas.get(rowIndex);

        switch(columnIndex) {
            case 0:
                return pelicula.getId();
            case 1:
                return pelicula.getTitulo();
            case 2:
                return pelicula.getGenero();
            case 3:
                return pelicula.getDuracion();
            case 4:
                return pelicula.getYear();
            default:
                return null;
        }
    }
}