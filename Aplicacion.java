package estacionamiento;

import java.util.Locale;
import java.util.Scanner;

public class Aplicacion {
    private final Scanner teclado = new Scanner(System.in);
    private static final int MAX_VEHICULOS = 50;

    public static void main(String[] args) {
        Aplicacion ap = new Aplicacion();
        int n = ap.pedirCantidad();
        Vehiculo[] vehiculos = ap.registrarVehiculos(n);
        int total = ap.calcularTotal(vehiculos);
        ap.mostrarReporte(vehiculos, total);
    }

    public int pedirCantidad() {
        return pedirEntero("Cantidad de vehiculos (1-50): ", 1, MAX_VEHICULOS);
    }

    /** Repite la lectura hasta obtener un entero dentro del intervalo. */
    private int pedirEntero(String mensaje, int minimo, int maximo) {
        int numero;
        do {
            System.out.print(mensaje);
            try {
                numero = Integer.parseInt(teclado.nextLine().trim());
                if (numero >= minimo && numero <= maximo) {
                    return numero;
                }
                System.out.printf("Ingrese un valor entre %d y %d.%n", minimo, maximo);
            } catch (NumberFormatException e) {
                System.out.println("Entrada no valida. Ingrese un numero entero.");
            }
        } while (true);
    }

    private boolean existePlaca(Vehiculo[] vehiculos, int registrados, String placa) {
        for (int i = 0; i < registrados; i++) {
            if (vehiculos[i].getPlaca().equals(placa)) {
                return true;
            }
        }
        return false;
    }

    private String pedirPlaca(Vehiculo[] vehiculos, int registrados) {
        String placa;
        do {
            System.out.print("Placa: ");
            placa = teclado.nextLine().trim().toUpperCase(Locale.ROOT);
            if (!placa.matches("[A-Z0-9-]{3,10}")) {
                System.out.println("Use de 3 a 10 letras, numeros o guiones.");
            } else if (existePlaca(vehiculos, registrados, placa)) {
                System.out.println("La placa ya fue registrada.");
            } else {
                return placa;
            }
        } while (true);
    }

    public Vehiculo[] registrarVehiculos(int n) {
        if (n < 1 || n > MAX_VEHICULOS) {
            throw new IllegalArgumentException("Cantidad fuera de rango.");
        }
        Vehiculo[] vehiculos = new Vehiculo[n];
        for (int i = 0; i < n; i++) {
            System.out.println("\nVehiculo " + (i + 1));
            int tipo = pedirEntero("Tipo (1: Auto, 2: Moto): ", 1, 2);
            String placa = pedirPlaca(vehiculos, i);
            int horas = pedirEntero("Horas (1-24): ", 1, 24);
            if (tipo == 1) {
                vehiculos[i] = new Auto(placa, horas);
            } else {
                vehiculos[i] = new Moto(placa, horas);
            }
        }
        return vehiculos;
    }

    public int calcularTotal(Cobrable[] cobros) {
        int total = 0;
        for (Cobrable cobro : cobros) {
            total += cobro.calcularImporte();
        }
        return total;
    }

    public void mostrarReporte(Vehiculo[] vehiculos, int total) {
        System.out.println("\nREPORTE DE ESTACIONAMIENTO");
        System.out.printf("%-12s %-10s %6s %12s%n", "Placa", "Tipo", "Horas", "Importe S/");
        for (Vehiculo vehiculo : vehiculos) {
            System.out.printf("%-12s %-10s %6d %12d%n", vehiculo.getPlaca(),
                    vehiculo.getTipo(), vehiculo.getHoras(), vehiculo.calcularImporte());
        }
        System.out.println("Vehiculos registrados: " + vehiculos.length);
        System.out.println("Recaudacion total: S/ " + total);
    }
}
