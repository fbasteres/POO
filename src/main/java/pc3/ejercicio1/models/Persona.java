package pc3.ejercicio1.models;

public class Persona {
    private String nombre;
    private String apellidos;
    private int edad;
    private String semestre;
    private String carrera;

    public Persona(String nombre, String apellidos, int edad, String semestre, String carrera){
        this.nombre = nombre;
        this.apellidos = apellidos;
        this.edad = edad;
        this.semestre = semestre;
        this.carrera = carrera;
    }

    public String getNombre() {
        return nombre;
    }

    public String getApellidos() {
        return apellidos;
    }

    public int getEdad() {
        return edad;
    }

    public String getCarrera() {
        return carrera;
    }

    public String getSemestre() {
        return semestre;
    }
}
