package ejercicio1;

public class Contador {
    public static int totalInstancias = 0;

    public Contador() {
        totalInstancias++;
    }

    public static int getTotalInstancias() {
        return totalInstancias;
    }

    public static void main(String[] args) {
        System.out.println("Instancias al inicio: " + Contador.getTotalInstancias());

        Contador c1 = new Contador();
        Contador c2 = new Contador();
        Contador c3 = new Contador();

        System.out.println("Instancias creadas: " + Contador.getTotalInstancias());
    }
}