package pc3.ejercicio1.services;

import java.util.ArrayList;
import pc3.ejercicio1.models.Persona;

public class PersonaService {
    // Metodo para imprimir datos de arraylist
    public void imprimirDatos(ArrayList<Persona> lista) {
        for (Persona p : lista) {
            System.out.println("Nombres: " + p.getNombre());
            System.out.println("Apellidos: " + p.getApellidos());
            System.out.println("Semestre: " + p.getSemestre());
            System.out.println("Carrera: " + p.getCarrera());
            System.out.println("____________________________");
        }
    }
}