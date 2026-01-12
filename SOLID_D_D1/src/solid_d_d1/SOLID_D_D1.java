/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package solid_d_d1;
import java.util.Scanner;
/**
 *
 * @author Lenovot490
 */
public class SOLID_D_D1 {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        // TODO code application logic here
        
        Scanner sc = new Scanner(System.in);

        Libro libro = null;
        IGuardarLibro guardar = null;

        System.out.println("Seleccione el tipo de libro:");
        System.out.println("1. Libro Nuevo");
        System.out.println("2. Libro Antiguo");
        System.out.print("Opcion: ");
        int opcion = sc.nextInt();
        sc.nextLine();

        switch (opcion) {
            case 1:
                libro = new LibroNuevo();
                guardar = (IGuardarLibro) libro;
                break;

            case 2:
                libro = new LibroAntiguo();
                guardar = (IGuardarLibro) libro;
                break;

            default:
                System.out.println("Opcion invalida");
                return;
        }

        LibroService service = new LibroService(guardar);
        service.procesarLibro(libro);
    }
    }
    

