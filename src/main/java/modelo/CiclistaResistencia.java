package modelo;

public class CiclistaResistencia extends Competidor {
    private double kilometrosRecorridos;

    public CiclistaResistencia(String nombre, int edad, String pais, int ranking, double estatura, double peso, double kilometrosRecorridos) {
        super(nombre, edad, pais, ranking, estatura, peso);
        this.kilometrosRecorridos = kilometrosRecorridos;
    }

    public double getKilometrosRecorridos() {
        return kilometrosRecorridos;
    }

    @Override
    public String toString() {
        return super.toString() + " [Tipo: Resistencia, Km=" + kilometrosRecorridos + "]";
    }
}
