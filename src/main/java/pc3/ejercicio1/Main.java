package pc3.ejercicio1;

import java.util.ArrayList;
import pc3.ejercicio1.models.Persona;
import pc3.ejercicio1.services.PersonaService;

public class Main {
    public static void main(String[] args) {
        // Instanciar el objeto persona1 pero tipo lista
        ArrayList<Persona> persona1 = new ArrayList<>();

        // Agregamos una persona a la lista
        Persona p = new Persona(
                "Fernando Javier",
                "Ramirez Basteres",
                29,
                "IV",
                "Ingenieria de Sistemas e Informática"
        );

        // agregar a la lista
        persona1.add(p);

        // crear objeto service
        PersonaService service = new PersonaService();

        // imprimir usando el servicio
        service.imprimirDatos(persona1);
    }
}