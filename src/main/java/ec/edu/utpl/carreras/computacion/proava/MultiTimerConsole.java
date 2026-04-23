package ec.edu.utpl.carreras.computacion.proava;

/**
 * Hello world!
 */
public class MultiTimerConsole {
    public static void main(String[] args) {
        TimerTask taskA = new TimerTask("Temporizador A", 8);
        TimerTask taskB = new TimerTask("Temporizador B", 6);
        TimerTask taskC = new TimerTask("Temporizador C", 3);

        new Thread(taskA, "Hilo-A").start();
        new Thread(taskB, "Hilo-B").start();
        new Thread(taskC, "Hilo-C").start();
    }
}
