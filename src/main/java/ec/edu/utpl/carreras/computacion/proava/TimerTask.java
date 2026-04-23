package ec.edu.utpl.carreras.computacion.proava;

public class TimerTask implements Runnable {
private final String name;
    private int seconds;

    public TimerTask(String name, int seconds) {
        this.name = name;
        this.seconds = seconds;
    }

    @Override
    public void run() {
        while (seconds > 0) {
            System.out.printf("%s: %d segundos restantes%n", name, seconds);
            seconds--;
            try {
                Thread.sleep(1000); // Pausa real de 1 segundo
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
                return;
            }
        }
                // Mensaje final por cada hilo (nuevo en Parte 4)
                System.out.printf("%s: ¡Tiempo!%n", name);
    }
}


