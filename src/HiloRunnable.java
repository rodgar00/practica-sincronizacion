public class HiloRunnable implements Runnable {
    private String nombre;
    private Contador contador;

    public HiloRunnable(String nombre, Contador contador) {
        this.nombre = nombre;
        this.contador = contador;
    }

    @Override
    public void run() {
        synchronized (contador) {
            for (int i = 0; i < 5000; i++) {
                contador.incrementa();
            }
        }
        System.out.println(nombre + " terminado:" + contador.getValor());
    }
}