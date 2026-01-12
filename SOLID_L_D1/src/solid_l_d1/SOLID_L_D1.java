/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package solid_l_d1;
import java.util.Scanner;
/**
 *
 * @author Lenovot490
 */
public class SOLID_L_D1 {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        // TODO code application logic here
        Scanner sc = new Scanner(System.in);

        System.out.println("Seleccione el tipo de libro:");
        System.out.println("1. Libro Nuevo");
        System.out.println("2. Libro Antiguo");
        int opcion = sc.nextInt();
        sc.nextLine(); 

        Libro libro = null;

        switch (opcion) {
            case 1:
                libro = new LibroNuevo();
                break;

            case 2:
                libro = new LibroAntiguo();
                break;

            default:
                System.out.println("Opcion no valida");
                return;
        }

      
        libro.ingresarDatos();

   
        IGuardar guardar = (IGuardar) libro;
        IVerificacion verificar = (IVerificacion) libro;
        IMostrarDatos mostrar = (IMostrarDatos) libro;

        guardar.guardar(libro);
        verificar.verificar(libro);
        mostrar.mostrar(libro);
    }
    
    
}
