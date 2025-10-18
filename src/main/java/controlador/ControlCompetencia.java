package controlador;

import modelo.*;
import java.util.Scanner;

public class ControlCompetencia {

    public void ejecutar() {
        Scanner sc = new Scanner(System.in);
        Competencia competencia = new Competencia();

        System.out.println("=======================================");
        System.out.println("  MUNDIAL DE CICLISMO DE PISTA - CALI ");
        System.out.println("  Velódromo Alcides Nieto Patiño");
        System.out.println("=======================================\n");

        System.out.print("¿Cuántos competidores desea registrar? ");
        int cantidad = sc.nextInt();
        sc.nextLine(); // limpiar buffer

        for (int i = 0; i < cantidad; i++) {
            System.out.println("\n--- COMPETIDOR #" + (i + 1) + " ---");

            System.out.print("Nombre: ");
            String nombre = sc.nextLine();

            System.out.print("Edad: ");
            int edad = sc.nextInt();
            sc.nextLine();

            System.out.print("País: ");
            String pais = sc.nextLine();

            System.out.print("Ranking mundial: ");
            int ranking = sc.nextInt();

            System.out.print("Estatura (m): ");
            double estatura = sc.nextDouble();

            System.out.print("Peso (kg): ");
            double peso = sc.nextDouble();

            System.out.print("¿Tipo de ciclista? (1. Velocidad / 2. Resistencia): ");
            int tipo = sc.nextInt();

            if (tipo == 1) {
                System.out.print("Potencia (watts): ");
                double potencia = sc.nextDouble();
                sc.nextLine();
                CiclistaVelocidad v = new CiclistaVelocidad(nombre, edad, pais, ranking, estatura, peso, potencia);
                competencia.agregarCompetidor(v);
            } else {
                System.out.print("Kilómetros recorridos: ");
                double km = sc.nextDouble();
                sc.nextLine();
                CiclistaResistencia r = new CiclistaResistencia(nombre, edad, pais, ranking, estatura, peso, km);
                competencia.agregarCompetidor(r);
            }
        }

        System.out.println("\n" + competencia.mostrarCompetidores());

        System.out.print("\n¿Desea actualizar el ranking? (s/n): ");
        String resp = sc.nextLine();

        if (resp.equalsIgnoreCase("s")) {
            for (Competidor c : competencia.getCompetidores()) {
                System.out.print("Puntos obtenidos por " + c.getNombre() + ": ");
                int puntos = sc.nextInt();
                c.actualizarRanking(puntos);
            }

            System.out.println("\n=== RANKING ACTUALIZADO ===");
            System.out.println(competencia.mostrarCompetidores());
        }

        System.out.println("\nFin del registro del Mundial de Ciclismo 🚴‍♂️");
        sc.close();
    }
}
