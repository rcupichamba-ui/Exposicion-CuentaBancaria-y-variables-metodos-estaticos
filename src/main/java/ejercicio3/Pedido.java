package ejercicio3;

public class Pedido {
    private String cliente;
    private double subtotal;

    public Pedido(String cliente, double subtotal) {
        this.cliente = cliente;
        this.subtotal = subtotal;
    }

    public String getCliente() {
        return cliente;
    }

    public double getSubtotal() {
        return subtotal;
    }

    // Clase estática anidada
    public static class CalculadoraImpuestos {
        public static final double IVA_ECUADOR = 0.15; // 15% por defecto

        // Calcula subtotal + IVA (15% en Ecuador)
        public static double calcularTotal(double subtotal) {
            return calcularTotal(subtotal, IVA_ECUADOR);
        }

        // Calcula subtotal + IVA ajustable por parámetro (ej. 0.15, 0.12, 0.05)
        public static double calcularTotal(double subtotal, double porcentajeIva) {
            return subtotal + (subtotal * porcentajeIva);
        }
    }

    public static void main(String[] args) {
        Pedido pedido = new Pedido("Ronald", 100.0);

        double totalEcuador = Pedido.CalculadoraImpuestos.calcularTotal(pedido.getSubtotal());
        double totalAjustado = Pedido.CalculadoraImpuestos.calcularTotal(pedido.getSubtotal(), 0.05);

        System.out.println("Cliente: " + pedido.getCliente());
        System.out.println("Subtotal: $" + pedido.getSubtotal());
        System.out.println("Total con IVA 15% (Ecuador): $" + totalEcuador);
        System.out.println("Total con IVA 5% (ajustado): $" + totalAjustado);
    }
}