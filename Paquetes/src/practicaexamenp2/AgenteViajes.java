package practicaexamenp2;

public class AgenteViajes {
    private String nombre;
    private String idEmpleado;
    private String turno;
    private double salario;
    private SucursalAgencia sucursalAsignada$;

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public String getIdEmpleado() {
        return idEmpleado;
    }

    public void setIdEmpleado(String idEmpleado) {
        this.idEmpleado = idEmpleado;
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

    public SucursalAgencia getSucursalAsignada$() {
        return sucursalAsignada$;
    }

    public void setSucursalAsignada$(SucursalAgencia sucursalAsignada$) {
        this.sucursalAsignada$ = sucursalAsignada$;
    }

    public AgenteViajes(String nombre, String idEmpleado, String turno, double salario, SucursalAgencia sucursalAsignada$) {
        this.nombre = nombre;
        this.idEmpleado = idEmpleado;
        this.turno = turno;
        this.salario = salario;
        this.sucursalAsignada$ = sucursalAsignada$;
    }
    public void asignar(SucursalAgencia sucursalAgencia){
        this.sucursalAsignada$=sucursalAgencia;
    }

    @Override
    public String toString() {
        return "AgenteViajes{" +
                "nombre='" + nombre + '\'' +
                ", idEmpleado='" + idEmpleado + '\'' +
                ", turno='" + turno + '\'' +
                ", salario=" + salario +
                ", sucursalAsignada$=" + sucursalAsignada$ +
                '}';
    }
}
