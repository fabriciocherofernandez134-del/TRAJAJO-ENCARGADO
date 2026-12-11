package estacionamiento;

public class Auto extends Vehiculo {
    private static final int TARIFA_POR_HORA = 5;

    public Auto(String placa, int horas) {
        super(placa, horas);
    }

    @Override
    public int calcularImporte() {
        return getHoras() * TARIFA_POR_HORA;
    }

    @Override
    public String getTipo() {
        return "Auto";
    }
}
