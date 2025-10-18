package modelo;

import java.util.ArrayList;

public class Competencia {
    private ArrayList<Competidor> competidores;

    public Competencia() {
        competidores = new ArrayList<>();
    }

    public void agregarCompetidor(Competidor c) {
        competidores.add(c);
    }

    public String mostrarCompetidores() {
        StringBuilder sb = new StringBuilder("=== COMPETIDORES REGISTRADOS ===\n");
        for (Competidor c : competidores) {
            sb.append(c.toString()).append("\n");
        }
        return sb.toString();
    }

    public ArrayList<Competidor> getCompetidores() {
        return competidores;
    }
}
