package main;

import modelo.CuentaBancaria;

public class Main {
    public static void main(String[] args) {
        System.out.println("Cuentas iniciales: " + CuentaBancaria.getTotalCuentas());

        CuentaBancaria c1 = new CuentaBancaria("Ronald", 150.0);
        CuentaBancaria c2 = new CuentaBancaria("Sebastián", 300.0);

        c1.depositar(50.0);
        c1.mostrarDatos();
        c2.mostrarDatos();

        System.out.println("Total de cuentas creadas: " + CuentaBancaria.getTotalCuentas());

        CuentaBancaria.cambiarNombreBanco("Banco del Norte");
        System.out.println("\n--- Después de cambiar el nombre del banco ---");
        c1.mostrarDatos();
        c2.mostrarDatos();
    }
}