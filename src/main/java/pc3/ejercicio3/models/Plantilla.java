package pc3.ejercicio3.models;

public class Plantilla<T> {
    private T color;
    private T marca;
    private T motor;
    private T modelo;

    public Plantilla() {}

    public Plantilla(T color, T marca, T motor, T modelo) {
        this.color = color;
        this.marca = marca;
        this.motor = motor;
        this.modelo = modelo;
    }

    public T getColor() {
        return color;
    }
    public void setColor(T color) {
        this.color = color;
    }

    public T getMarca() {
        return marca;
    }
    public void setMarca(T marca) {
        this.marca = marca;
    }

    public T getMotor() {
        return motor;
    }
    public void setMotor(T motor) {
        this.motor = motor;
    }

    public T getModelo() {
        return modelo;
    }
    public void setModelo(T modelo) {
        this.modelo = modelo;
    }

    @Override
    public String toString() {
        return "color: " + color + "\n" +
                "marca: " + marca + "\n" +
                "motor: " + motor + "\n" +
                "modelo: " + modelo;
    }
}