package practicaexamenp2;

public class PaqueteTuristico extends Viaje {

private boolean incluyealojamineto;
private int duracionNOches;

    public boolean isIncluyealojamineto() {
        return incluyealojamineto;
    }

    public void setIncluyealojamineto(boolean incluyealojamineto) {
        this.incluyealojamineto = incluyealojamineto;
    }

    public int getDuracionNOches() {
        return duracionNOches;
    }

    public void setDuracionNOches(int duracionNOches) {
        this.duracionNOches = duracionNOches;
    }

    public PaqueteTuristico(String idViaje, String destino, String fechaSalida, String fechaRegreso, double precioBase, int cupoDisponbile, boolean incluyealojamineto, int duracionNOches) {
        super(idViaje, destino, fechaSalida, fechaRegreso, precioBase, cupoDisponbile);
        this.incluyealojamineto = incluyealojamineto;
        this.duracionNOches = duracionNOches;
    }

    @Override
    public String toString() {
        return "PaqueteTuristico{" +
                "incluyealojamineto=" + incluyealojamineto +
                ", duracionNOches=" + duracionNOches +
                "idViaje='" + getIdViaje() + '\'' +
                ", destino='" + getDestino() + '\'' +
                ", fechaSalida='" + getFechaSalida() + '\'' +
                ", fechaRegreso='" + getFechaRegreso() + '\'' +
                ", precioBase=" + getPrecioBase() +
                ", cupoDisponbile=" + getCupoDisponbile() +
                '}';
    }
}
