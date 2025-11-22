package pc3.ejercicio2;

import models.Dia;
import services.DiaService;
import services.DiaServiceImpl;

import java.util.List;

public class Main {
    public static void main(String[] args) {

        DiaService servicio = new DiaServiceImpl();

        // Lista de cursos
        System.out.println("1) [Programacion orientada a objetos, IA, ITIL]");

        // Lista inicial usando servicio
        List<Dia> dias = servicio.inicializarDias();
        servicio.imprimir("2)", dias);

        // Reemplazar miercoles
        servicio.reemplazarDia(dias, 2, "Base de datos");
        servicio.imprimir("3)", dias);

        // eliminar base de datos
        servicio.eliminarDia(dias, 2);
        servicio.imprimir("4)", dias);

        // Reemplazar valores perdidos
        servicio.reemplazarDia(dias, 2, "miercoles");
        servicio.reemplazarDia(dias, 3, "xxxxxxx");
        servicio.reemplazarDia(dias, 4, "viernes");
        servicio.imprimir("5)", dias);
    }
}