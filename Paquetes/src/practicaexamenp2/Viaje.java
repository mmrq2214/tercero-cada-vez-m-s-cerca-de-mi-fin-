package practicaexamenp2;

public class Viaje {
    private String idViaje;
    private String destino;
    private String fechaSalida;
    private String fechaRegreso;
    private double precioBase;
    private int cupoDisponbile;

    public String getIdViaje() {
        return idViaje;
    }

    public void setIdViaje(String idViaje) {
        this.idViaje = idViaje;
    }

    public String getDestino() {
        return destino;
    }

    public void setDestino(String destino) {
        this.destino = destino;
    }

    public String getFechaSalida() {
        return fechaSalida;
    }

    public void setFechaSalida(String fechaSalida) {
        this.fechaSalida = fechaSalida;
    }

    public String getFechaRegreso() {
        return fechaRegreso;
    }

    public void setFechaRegreso(String fechaRegreso) {
        this.fechaRegreso = fechaRegreso;
    }

    public double getPrecioBase() {
        return precioBase;
    }

    public void setPrecioBase(double precioBase) {
        this.precioBase = precioBase;
    }

    public int getCupoDisponbile() {
        return cupoDisponbile;
    }

    public void setCupoDisponbile(int cupoDisponbile) {
        this.cupoDisponbile = cupoDisponbile;
    }

    public Viaje(String idViaje, String destino, String fechaSalida, String fechaRegreso, double precioBase, int cupoDisponbile) {
        this.idViaje = idViaje;
        this.destino = destino;
        this.fechaSalida = fechaSalida;
        this.fechaRegreso = fechaRegreso;
        this.precioBase = precioBase;
        this.cupoDisponbile = cupoDisponbile;

    }

    @Override
    public String toString() {
        return "Viaje{" +
                "idViaje='" + idViaje + '\'' +
                ", destino='" + destino + '\'' +
                ", fechaSalida='" + fechaSalida + '\'' +
                ", fechaRegreso='" + fechaRegreso + '\'' +
                ", precioBase=" + precioBase +
                ", cupoDisponbile=" + cupoDisponbile +
                '}';
    }
    public double calculo(){
        double precioFinal= precioBase*0.10;
         precioFinal += precioBase;
        return  precioFinal ;

    }

}

