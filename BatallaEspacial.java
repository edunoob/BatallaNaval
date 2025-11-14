package TrabajoHilos;

import java.util.ArrayList;
import java.util.List;

public class BatallaEspacial {

    public static void main(String[] args) {
        List<Thread> hilos = new ArrayList<>();
        List<NaveEstelar> naves = new ArrayList<>();

        // Crear naves Zorg (empiezan a la izquierda del centro)
        for (int i = 0; i < 5; i++) {
            NaveEstelar nave = new NaveEstelar("Zorg", i + 1, 0);
            naves.add(nave);
            hilos.add(new Thread(nave));
        }

        // Crear naves Blip (empiezan a la derecha del centro)
        for (int i = 0; i < 5; i++) {
            NaveEstelar nave = new NaveEstelar("Blip", i + 1, 200);
            naves.add(nave);
            hilos.add(new Thread(nave));
        }

        System.out.println("¡Comienza la batalla galáctica! \n");

        // Iniciar los hilos
        for (Thread hilo : hilos) {
            hilo.start();
        }

        // Esperar a que terminen
        for (Thread hilo : hilos) {
            try {
                hilo.join();
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
            }
        }

        System.out.println("\nLa batalla ha terminado");
        declararGanador(naves);
    }

    private static void declararGanador(List<NaveEstelar> naves) {
        int puntosZorg = 0;
        int puntosBlip = 0;

        for (NaveEstelar nave : naves) {
            int distancia = nave.distanciaAlCentro();
            int puntos = 100 - Math.min(distancia, 100); // más cerca = más puntos
            if (nave.getCivilizacion().equals("Zorg")) {
                puntosZorg += puntos;
            } else {
                puntosBlip += puntos;
            }
        }

        System.out.printf("\nResultado final:%nZorg: %d puntos%nBlip: %d puntos%n", puntosZorg, puntosBlip);

        if (puntosZorg > puntosBlip) {
            System.out.println("\n¡Los Zorg dominan la galaxia!");
        } else if (puntosBlip > puntosZorg) {
            System.out.println("\n¡Los Blip conquistan el universo!");
        } else {
            System.out.println("\n¡Empate cósmico!");
        }
    }
}