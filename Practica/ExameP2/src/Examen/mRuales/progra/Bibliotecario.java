package Examen.mRuales.progra;

import java.util.Scanner;

public class Bibliotecario {
    private String nombre;
    private String id;
    private String turno;
    private double salario;
    private Biblioteca biblioteca;
    Scanner sc= new Scanner(System.in);
/*Metodos de Java*/
    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
    }

    public String getTurno() {
        return turno;
    }

    public void setTurno(String turno) {
        this.turno = turno;
    }

    public double getSalario() {
        return salario;
    }

    public void setSalario(double salario) {
        this.salario = salario;
    }

    public Biblioteca getBiblioteca() {
        return biblioteca;
    }

    public void setBiblioteca(Biblioteca biblioteca) {
        this.biblioteca = biblioteca;
    }
    /*Constructores */

    public Bibliotecario(String nombre, String id, String turno, double salario, Biblioteca biblioteca) {
        this.nombre = nombre;
        this.id = id;
        this.turno = turno;
        this.salario = salario;
        this.biblioteca = biblioteca;
    }
    /*Metodos de trst*/
    public  void asignar( Biblioteca biblioteca){
    this.biblioteca= biblioteca;

    }

}
