public class Lanzador {
    public static void main(String[] args) throws InterruptedException {
        Contador cont = new Contador(0);

        Thread h1 = new Thread(new HiloRunnable("Sumador 1", cont));
        Thread h2 = new Thread(new HiloRunnable("Sumador 2", cont));
        Thread h3 = new Thread(new HiloRunnable("Sumador 3", cont));
        Thread h4 = new Thread(new HiloRunnable("Sumador 4", cont));
        Thread h5 = new Thread(new HiloRunnable("Sumador 5", cont));

        h1.start();
        h2.start();
        h3.start();
        h4.start();
        h5.start();


        System.out.println("Valor final del contador: " + cont.getValor());
    }
}