/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package solid_l_d1;

/**
 *
 * @author Lenovot490
 */
public class LibroAntiguo extends Libro implements IGuardar,IVerificacion,IMostrarDatos{
        @Override
    public void ingresarDatos() {

        System.out.println("---- INGRESE DATOS DEL LIBRO ANTIGUO ----");

        System.out.print("Ingrese el titulo: ");
        titulo = ac.nextLine();

        System.out.print("Ingrese el autor: ");
        autor = ac.nextLine();

        System.out.print("Ingrese el anio de publicacion: ");
        anio = ac.nextInt();
        ac.nextLine(); 

        System.out.println("--------------------------------------");
    }

    @Override
    public void guardar(Libro libro) {
        System.out.println("Libro antiguo guardado correctamente.");
    }

    @Override
    public void verificar(Libro libro) {
        if (anio < 1950) {
            System.out.println("Este libro es patrimonial.");
        } else {
            System.out.println("Este libro no es patrimonial.");
        }
    }

    @Override
    public void mostrar(Libro libro) {
        System.out.println("Titulo: " + titulo);
        System.out.println("Autor: " + autor);
        System.out.println("Anio: " + anio);
    }
}
