//1. Crea un programa que lance 5 hilos, cada uno incrementará una variable contador
// de tipo entero, compartida por todos, 5000 veces y luego saldrá.
// Comprobar el resultado final de la variable ¿el resultado es correcto?

public class Contador {
    private Integer c;

    public Contador(int c) {
        this.c = c;
    }

    public void incrementa() {
        c++;
    }

    public int getValor() {
        return c;
    }
}
