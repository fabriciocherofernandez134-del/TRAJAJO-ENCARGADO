package estacionamiento;

public class Pruebas {
    public static void main(String[] args) {
        probarTarifas();
        probarTotal();
        probarDatosInvalidos();
    }

    private static void verificar(String caso, boolean correcto) {
        if (!correcto) {
            throw new AssertionError(caso);
        }
        System.out.println("OK: " + caso);
    }

    private static void probarTarifas() {
        verificar("Auto, 2 horas = S/10", new Auto("ABC-123", 2).calcularImporte() == 10);
        verificar("Moto, 3 horas = S/9", new Moto("MOT-456", 3).calcularImporte() == 9);
        verificar("Limite 1 hora", new Moto("MOT-001", 1).calcularImporte() == 3);
        verificar("Limite 24 horas", new Auto("AUT-024", 24).calcularImporte() == 120);
    }

    private static void probarTotal() {
        Cobrable[] cobros = {new Auto("ABC-123", 2), new Moto("MOT-456", 3)};
        verificar("Total polimorfico = S/19", new Aplicacion().calcularTotal(cobros) == 19);
    }

    private static void probarDatosInvalidos() {
        try {
            new Auto("ABC-123", 0);
            throw new AssertionError("Se aceptaron 0 horas");
        } catch (IllegalArgumentException e) {
            System.out.println("OK: 0 horas rechazadas");
        }
        try {
            new Moto("?", 2);
            throw new AssertionError("Se acepto placa invalida");
        } catch (IllegalArgumentException e) {
            System.out.println("OK: placa invalida rechazada");
        }
    }
}
