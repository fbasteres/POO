package pc3.ejercicio3.services;

import pc3.ejercicio3.models.Plantilla;

public interface PlantillaService {
    Plantilla<String> crearVehiculoString(String color, String marca, String modelo);
    Plantilla<Integer> crearVehiculoMotor(Integer motor);
    void imprimirVehiculo(Plantilla<?> plantilla);
}
