package TrabajoHilos;

import java.util.concurrent.ThreadLocalRandom;

public class NaveEstelar implements Runnable {

    private static final Object bloqueo = new Object(); // objeto compartido para sincronización
    private static final int LIMITE = 100; // pasos máximos

    private String civilizacion;
    private int posicion;
    private int id;
    private static int centroGalaxia = 100; // posición central para determinar el ganador

    public NaveEstelar(String civilizacion, int id, int posicionInicial) {
        this.civilizacion = civilizacion;
        this.id = id;
        this.posicion = posicionInicial;
    }

    @Override
    public void run() {
        for (int i = 0; i < LIMITE; i++) {
            mover();
            try {
                Thread.sleep(50); // pausa para simular movimiento
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
                System.out.println(civilizacion + " " + id + " interrumpida.");
            }
        }
    }

    private void mover() {
        synchronized (bloqueo) {
            // Movimiento aleatorio: 1 a 3 pasos
            int avance = ThreadLocalRandom.current().nextInt(1, 4);

            if (civilizacion.equals("Zorg")) {
                posicion += avance; // se mueve hacia la derecha
            } else {
                posicion -= avance; // se mueve hacia la izquierda
            }

            System.out.printf("%s-%d -> Posición: %d%n", civilizacion, id, posicion);
        }
    }

    public int distanciaAlCentro() {
        return Math.abs(posicion - centroGalaxia);
    }

    public String getCivilizacion() {
        return civilizacion;
    }

    public int getPosicion() {
        return posicion;
    }
}