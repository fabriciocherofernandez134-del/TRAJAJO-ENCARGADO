package estacionamiento;

public class Moto extends Vehiculo {
    private static final int TARIFA_POR_HORA = 3;

    public Moto(String placa, int horas) {
        super(placa, horas);
    }

    @Override
    public int calcularImporte() {
        return getHoras() * TARIFA_POR_HORA;
    }

    @Override
    public String getTipo() {
        return "Moto";
    }
}
