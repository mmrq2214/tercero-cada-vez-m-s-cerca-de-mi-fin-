package practicaexamenp2;

import java.util.ArrayList;

public class Excursion extends Viaje {

private String puntoEncuentro;
private ArrayList<String> actividadesIncluidas;

    public String getPuntoEncuentro() {
        return puntoEncuentro;
    }

    public void setPuntoEncuentro(String puntoEncuentro) {
        this.puntoEncuentro = puntoEncuentro;
    }

    public ArrayList<String> getActividadesIncluidas() {
        return actividadesIncluidas;
    }

    public void setActividadesIncluidas(ArrayList<String> actividadesIncluidas) {
        this.actividadesIncluidas = actividadesIncluidas;
    }

    public Excursion(String idViaje, String destino, String fechaSalida, String fechaRegreso, double precioBase, int cupoDisponbile, String puntoEncuentro) {
        super(idViaje, destino, fechaSalida, fechaRegreso, precioBase, cupoDisponbile);
        this.puntoEncuentro = puntoEncuentro;
        this.actividadesIncluidas = new ArrayList<>();
    }

    @Override
    public String toString() {
        return "Excursion{" +
                "puntoEncuentro='" + puntoEncuentro + '\'' +
                ", actividadesIncluidas=" + actividadesIncluidas +
                "idViaje='" + getIdViaje() + '\'' +
                ", destino='" + getDestino() + '\'' +
                ", fechaSalida='" + getFechaSalida() + '\'' +
                ", fechaRegreso='" + getFechaRegreso() + '\'' +
                ", precioBase=" + getPrecioBase()+
                ", cupoDisponbile=" + getCupoDisponbile() +
                '}';
    }
}
