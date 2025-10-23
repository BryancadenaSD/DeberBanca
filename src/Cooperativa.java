/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */

/**
 *
 * @author david
 */
public class Cooperativa {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        Cliente cliente1 = new Cliente("1234567890", "Ana López", "Av. Principal 101");
        Cliente cliente2 = new Cliente("0987654321", "Carlos Mena", "Calle Secundaria 202");
        Cliente cliente3 = new Cliente("1122334455", "Luisa Soto", "Urb. El Bosque 303");

        System.out.println("--- Instancias de la Clase Cliente ---");
        cliente1.imprimirDatos();
        cliente2.imprimirDatos();
        cliente3.imprimirDatos();

        // Instanciar 3 objetos de CuentaAhorro
        Cuenta cuenta1 = new Cuenta("AH-001", cliente1, 1500.50);
        Cuenta cuenta2 = new Cuenta("AH-002", cliente2, 550.75);
        Cuenta cuenta3 = new Cuenta("AH-003", cliente3, 10000.00);

        System.out.println("\n--- Instancias de la Clase CuentaAhorro ---");
        cuenta1.imprimirDatos();
        cuenta2.imprimirDatos();
        cuenta3.imprimirDatos();

        // Instanciar 3 objetos de Prestamo
        Prestamo prestamo1 = new Prestamo(1001, cliente1, 5000.00, 12);
        Prestamo prestamo2 = new Prestamo(1002, cliente2, 1200.00, 6);
        Prestamo prestamo3 = new Prestamo(1003, cliente3, 25000.00, 36);

        System.out.println("\n--- Instancias de la Clase Prestamo ---");
        prestamo1.imprimirDatos();
        prestamo2.imprimirDatos();
        prestamo3.imprimirDatos();
        // TODO code application logic here
    }
    
}
