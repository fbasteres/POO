package services;

import models.Dia;
import java.util.List;

public interface DiaService {
    List<Dia> inicializarDias();

    void reemplazarDia(List<Dia> lista, int index, String nuevoNombre);
    void eliminarDia(List<Dia> lista, int index);
    void imprimir(String titulo, List<Dia> lista);
}
