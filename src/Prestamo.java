/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

/**
 *
 * @author david
 */
public class Prestamo {
    private int idPrestamo;
    private Cliente cliente; // Relación con la clase Cliente
    private double montoPrincipal;
    private int plazoMeses;

    // 1. Constructor
    public Prestamo(int idPrestamo, Cliente cliente, double montoPrincipal, int plazoMeses) {
        this.idPrestamo = idPrestamo;
        this.cliente = cliente;
        this.montoPrincipal = montoPrincipal;
        this.plazoMeses = plazoMeses;
    }

    // 2. Métodos de Encapsulamiento (Getters y Setters)
    public int getIdPrestamo() {
        return idPrestamo;
    }

    public void setIdPrestamo(int idPrestamo) {
        this.idPrestamo = idPrestamo;
    }

    public Cliente getCliente() {
        return cliente;
    }

    public void setCliente(Cliente cliente) {
        this.cliente = cliente;
    }

    public double getMontoPrincipal() {
        return montoPrincipal;
    }

    public void setMontoPrincipal(double montoPrincipal) {
        this.montoPrincipal = montoPrincipal;
    }

    public int getPlazoMeses() {
        return plazoMeses;
    }

    public void setPlazoMeses(int plazoMeses) {
        this.plazoMeses = plazoMeses;
    }

    // 3. Regla de Negocio -> Imprimir (Calcula la cuota mensual de forma simplificada)
    public void imprimirDatos() {
        // Ejemplo simplificado: sin intereses, solo capital dividido por el plazo
        double cuotaMensual = this.montoPrincipal / this.plazoMeses;

        System.out.println("--- Datos del Préstamo ---");
        System.out.println("ID Préstamo: " + this.idPrestamo);
        System.out.println("Cliente: " + this.cliente.getNombre());
        System.out.println("Monto Principal: $" + String.format("%.2f", this.montoPrincipal));
        System.out.println("Plazo (meses): " + this.plazoMeses);
        System.out.println("Cuota Mensual Estimada (Capital): $" + String.format("%.2f", cuotaMensual));
        System.out.println("--------------------------");
    }
    
}
