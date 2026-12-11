package estacionamiento;

public abstract class Vehiculo implements Cobrable {
    private final String placa;
    private final int horas;

    public Vehiculo(String placa, int horas) {
        if (placa == null || !placa.matches("[A-Z0-9-]{3,10}")) {
            throw new IllegalArgumentException("Placa no valida.");
        }
        if (horas < 1 || horas > 24) {
            throw new IllegalArgumentException("Horas fuera de rango.");
        }
        this.placa = placa;
        this.horas = horas;
    }

    public String getPlaca() {
        return placa;
    }

    public int getHoras() {
        return horas;
    }

    public abstract String getTipo();
}
