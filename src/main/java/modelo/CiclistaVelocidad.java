package modelo;

public class CiclistaVelocidad extends Competidor {
    private double potencia; // en watts

    public CiclistaVelocidad(String nombre, int edad, String pais, int ranking, double estatura, double peso, double potencia) {
        super(nombre, edad, pais, ranking, estatura, peso);
        this.potencia = potencia;
    }

    public double getPotencia() {
        return potencia;
    }

    @Override
    public String toString() {
        return super.toString() + " [Tipo: Velocidad, Potencia=" + potencia + "W]";
    }
}
