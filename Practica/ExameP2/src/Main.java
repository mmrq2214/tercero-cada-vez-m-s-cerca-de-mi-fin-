import Examen.mRuales.progra.*;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {

        Biblioteca biblioteca= new Biblioteca("miguel","calderon","09388838",28);
        Libro libro= new Libro("Don pijote","trishte", "2214",22.1,true,"NO binario");
        biblioteca.agregar(libro);
        Bibliotecario bibliotecario= new Bibliotecario("Bicho", "2212120", "noche",200,biblioteca);
        bibliotecario.asignar(biblioteca);
        System.out.println(biblioteca);
        Revista revista=new Revista("sharon la hechizera","Sharon","331212",19.95,false,50);
        biblioteca.agregar(revista);
        biblioteca.mostrar();

    }
}