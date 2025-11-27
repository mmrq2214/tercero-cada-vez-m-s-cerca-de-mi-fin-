package Examen.mRuales.progra;

import java.lang.reflect.Array;
import java.util.ArrayList;
import java.util.Scanner;

public class Biblioteca {
    private String nombre;
    private String direccion;
    private String telefono;
    private ArrayList<Recurso> recursos;
    private int capacidad;
    Scanner sc= new Scanner(System.in);
    /*Metodos de Java*/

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



    public int getCapacidad() {
        return capacidad;
    }

    public void setCapacidad(int capacidad) {
        this.capacidad = capacidad;
    }
    /*Constructores */

    public Biblioteca(String nombre, String direccion, String telefono,  int capacidad) {
        this.nombre = nombre;
        this.direccion = direccion;
        this.telefono = telefono;
        this.recursos = new ArrayList<>();
        this.capacidad = capacidad;
    }
    /*Metodos de trst*/
    public void agregar (Recurso recurso){
           recursos.add(recurso);
    }
    public void mostrar(){
        for(Recurso recurso: recursos ){
            System.out.println(recurso);
        }
    }

    @Override
    public String toString() {
        return "Biblioteca{" +
                "nombre='" + nombre + '\'' +
                ", direccion='" + direccion + '\'' +
                ", telefono='" + telefono + '\'' +
                ", recursos=" + recursos +
                ", capacidad=" + capacidad +
                '}';
    }
}
