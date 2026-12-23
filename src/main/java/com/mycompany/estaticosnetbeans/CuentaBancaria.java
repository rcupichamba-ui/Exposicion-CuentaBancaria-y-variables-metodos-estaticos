package com.mycompany.estaticosnetbeans;


public class CuentaBancaria {
    // Atributos estáticos (compartidos por toda la clase)
    public static String nombreBanco = "Banco Imbabura";
    private static int totalCuentas = 0;

    // Atributos de instancia (propios de cada objeto)
    private String titular;
    private double saldo;

    public CuentaBancaria(String titular, double saldoInicial) {
        this.titular = titular;
        this.saldo = saldoInicial;
        totalCuentas++; // Incrementa cada vez que se crea un objeto
    }

    public void depositar(double monto) {
        if (monto > 0) {
            saldo += monto;
        }
    }

    public void mostrarDatos() {
        System.out.println("Banco: " + nombreBanco
                + " | Titular: " + titular
                + " | Saldo: $" + saldo);
    }

    // Método estático para consultar el total
    public static int getTotalCuentas() {
        return totalCuentas;
    }

    // Método estático para cambiar el nombre del banco para TODAS las cuentas
    public static void cambiarNombreBanco(String nuevoNombre) {
        nombreBanco = nuevoNombre;
    }
}