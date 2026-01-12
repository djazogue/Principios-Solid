package solid_l_d1;

/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

/**
 *
 * @author Lenovot490
 */
public class LibroNuevo extends Libro implements IGuardar,IVerificacion,IMostrarDatos {
    
      @Override
       public void ingresarDatos() {

        System.out.println("---- INGRESE DATOS DEL LIBRO NUEVO ----");

        System.out.print("Ingrese el titulo: ");
        titulo = ac.nextLine();

        System.out.print("Ingrese el autor: ");
        autor = ac.nextLine();

        System.out.print("Ingrese el anio de publicacion: ");
        anio = ac.nextInt();
        ac.nextLine(); 

        System.out.println("------------------------------------");
    }

    @Override
    public void guardar(Libro libro) {
        System.out.println("Libro nuevo guardado correctamente.");
    }

    @Override
    public void verificar(Libro libro) {
        System.out.println("Libro nuevo no es patrimonial.");
    }

    @Override
    public void mostrar(Libro libro) {
        System.out.println("Titulo: " + titulo);
        System.out.println("Autor: " + autor);
        System.out.println("Anio: " + anio);
    }


    
}
