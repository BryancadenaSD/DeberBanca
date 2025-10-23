/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

/**
 *
 * @author david
 */
public class Cuenta {
    // Atributos privados
    private String numeroCuenta;
    private Cliente titular; // Relación con la clase Cliente
    private double saldo;

    // 1. Constructor
    public Cuenta(String numeroCuenta, Cliente titular, double saldoInicial) {
        this.numeroCuenta = numeroCuenta;
        this.titular = titular;
        this.saldo = saldoInicial;
    }

    // 2. Métodos de Encapsulamiento (Getters y Setters)
    public String getNumeroCuenta() {
        return numeroCuenta;
    }

    public void setNumeroCuenta(String numeroCuenta) {
        this.numeroCuenta = numeroCuenta;
    }

    public Cliente getTitular() {
        return titular;
    }

    public void setTitular(Cliente titular) {
        this.titular = titular;
    }

    public double getSaldo() {
        return saldo;
    }

    // Nota: El saldo se suele modificar con métodos de negocio (depositar/retirar)
    // Pero se incluye el setter para completar la estructura solicitada.
    public void setSaldo(double saldo) {
        this.saldo = saldo;
    }

    // 3. Regla de Negocio -> Imprimir
    public void imprimirDatos() {
        System.out.println("--- Datos de la Cuenta de Ahorro ---");
        System.out.println("No. Cuenta: " + this.numeroCuenta);
        System.out.println("Titular: " + this.titular.getNombre() + " (" + this.titular.getCedula() + ")");
        System.out.println("Saldo Actual: $" + String.format("%.2f", this.saldo));
        System.out.println("------------------------------------");
    }
}
