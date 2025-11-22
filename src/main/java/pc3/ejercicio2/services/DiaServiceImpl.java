package services;

import models.Dia;
import java.util.ArrayList;
import java.util.List;

public class DiaServiceImpl implements DiaService {

    @Override
    public List<Dia> inicializarDias() {
        List<Dia> dias = new ArrayList<>();
        dias.add(new Dia("lunes"));
        dias.add(new Dia("martes"));
        dias.add(new Dia("miércoles"));
        dias.add(new Dia("jueves"));
        dias.add(new Dia("viernes"));
        dias.add(new Dia("sábado"));
        return dias;
    }

    @Override
    public void reemplazarDia(List<Dia> lista, int index, String nuevoNombre) {
        lista.get(index).setNombre(nuevoNombre);
    }

    @Override
    public void eliminarDia(List<Dia> lista, int index) {
        lista.remove(index);
    }

    @Override
    public void imprimir(String titulo, List<Dia> lista) {
        System.out.println(titulo + lista);
    }
}
