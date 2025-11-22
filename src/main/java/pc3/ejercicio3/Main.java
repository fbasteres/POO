package pc3.ejercicio3;

import pc3.ejercicio3.models.Plantilla;
import pc3.ejercicio3.services.PlantillaService;
import pc3.ejercicio3.services.PlantillaServiceImpl;

public class Main {

    public static void main(String[] args) {

        PlantillaService servicio = new PlantillaServiceImpl();

        // Todos los string
        Plantilla<String> autoStr =
                servicio.crearVehiculoString("Amarillo", "Mercedes Benz", "EQE SUV");

        // Motor entero
        Plantilla<Integer> autoMotor =
                servicio.crearVehiculoMotor(25);

        // Fusionar datos en una sola plantilla genérica
        Plantilla<Object> vehiculo = new Plantilla<>(
                autoStr.getColor(),
                autoStr.getMarca(),
                autoMotor.getMotor(),
                autoStr.getModelo()
        );

        servicio.imprimirVehiculo(vehiculo);
    }
}
