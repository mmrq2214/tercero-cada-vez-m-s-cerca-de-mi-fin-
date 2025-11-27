package practicaexamenp2;

import java.util.ArrayList;

public class SucursalAgencia {
    private String nombre;
    private String direccion;
    private String telefono;
    private ArrayList<Viaje> catalogoViajes;
    private double presupuestoMensual;

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public String getDireccion() {
        return direccion;
    }

    public void setDireccion(String direccion) {
        this.direccion = direccion;
    }

    public String getTelefono() {
        return telefono;
    }

    public void setTelefono(String telefono) {
        this.telefono = telefono;
    }

    public ArrayList<Viaje> getCatalogoViajes() {
        return catalogoViajes;
    }

    public void setCatalogoViajes(ArrayList<Viaje> catalogoViajes) {
        this.catalogoViajes = catalogoViajes;
    }

    public double getPresupuestoMensual() {
        return presupuestoMensual;
    }

    public void setPresupuestoMensual(double presupuestoMensual) {
        this.presupuestoMensual = presupuestoMensual;
    }

    public SucursalAgencia(String nombre, String direccion, String telefono, double presupuestoMensual) {
        this.nombre = nombre;
        this.direccion = direccion;
        this.telefono = telefono;
        this.catalogoViajes = new ArrayList<>();
        this.presupuestoMensual = presupuestoMensual;
    }
    public void agregar(Viaje viaje){
        catalogoViajes.add(viaje);
    }
    public void mostrar(){
        for (Viaje viaje:catalogoViajes){
            System.out.println(viaje);
        }
    }

    @Override
    public String toString() {
        return "SucursalAgencia{" +
                "nombre='" + nombre + '\'' +
                ", direccion='" + direccion + '\'' +
                ", telefono='" + telefono + '\'' +
                ", presupuestoMensual=" + presupuestoMensual +
                '}';
    }
}
