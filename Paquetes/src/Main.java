import practicaexamenp2.Excursion;
import practicaexamenp2.PaqueteTuristico;
import practicaexamenp2.SucursalAgencia;
import practicaexamenp2.Viaje;

public class Main {
    public static void main(String[] args) {

        SucursalAgencia sucursalAgencia= new SucursalAgencia("trst","calderon","099",22);
        Excursion excursion =new Excursion("221412","Amsterdam","18 de 2030 ","Tal vez",219.1,1,"Distrito rojo");
        PaqueteTuristico paquete=new PaqueteTuristico("22121","bora bora","22 de n","27 de noc",17.95,8,true,2);
        sucursalAgencia.agregar(paquete);
        sucursalAgencia.agregar(excursion);
        sucursalAgencia.mostrar();
        System.out.println(paquete.calculo());
        System.out.println(excursion.calculo());


        }
    }
