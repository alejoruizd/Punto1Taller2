package modelo;

public class Competidor {
    private String nombre;
    private int edad;
    private String pais;
    private int ranking;
    private double estatura;
    private double peso;

    public Competidor(String nombre, int edad, String pais, int ranking, double estatura, double peso) {
        this.nombre = nombre;
        this.edad = edad;
        this.pais = pais;
        this.ranking = ranking;
        this.estatura = estatura;
        this.peso = peso;
    }

    // Getters
    public String getNombre() { return nombre; }
    public int getEdad() { return edad; }
    public String getPais() { return pais; }
    public int getRanking() { return ranking; }
    public double getEstatura() { return estatura; }
    public double getPeso() { return peso; }

    // Método para actualizar el ranking
    public void actualizarRanking(int puntos) {
        int nuevoRanking = ranking - (puntos / 10);
        if (nuevoRanking < 1) nuevoRanking = 1;
        this.ranking = nuevoRanking;
    }

    // Representación textual
    @Override
    public String toString() {
        return "Competidor{" +
               "nombre='" + nombre + '\'' +
               ", edad=" + edad +
               ", pais='" + pais + '\'' +
               ", ranking=" + ranking +
               ", estatura=" + estatura +
               ", peso=" + peso +
               '}';
    }
}
