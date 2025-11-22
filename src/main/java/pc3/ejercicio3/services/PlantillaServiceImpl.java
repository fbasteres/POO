package pc3.ejercicio3.services;

import pc3.ejercicio3.models.Plantilla;

public class PlantillaServiceImpl implements PlantillaService {

    public Plantilla<String> crearVehiculoString(String color, String marca, String modelo) {
        Plantilla<String> p = new Plantilla<>();
        p.setColor(color);
        p.setMarca(marca);
        p.setModelo(modelo);
        return p;
    }


    public Plantilla<Integer> crearVehiculoMotor(Integer motor) {
        Plantilla<Integer> p = new Plantilla<>();
        p.setMotor(motor);
        return p;
    }


    public void imprimirVehiculo(Plantilla<?> plantilla) {
        System.out.println("=== Datos del vehículo ===");
        System.out.println(plantilla);
    }
}