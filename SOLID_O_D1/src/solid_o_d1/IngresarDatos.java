/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package solid_o_d1;

import java.util.Scanner;

/**
 *
 * @author Lenovot490
 */
public class IngresarDatos {
     public void ingresarDatos(Libro libro) {
        Scanner ac = new Scanner(System.in);

        System.out.println("---- INGRESE DATOS DEL LIBRO ----");

        System.out.print("Ingrese el titulo: ");
        libro.setTitulo(ac.nextLine());

        System.out.print("Ingrese el autor: ");
        libro.setAutor(ac.nextLine());

        System.out.print("Ingrese el anio de publicacion: ");
        libro.setAnio(ac.nextInt());

        System.out.println("-------------------------------");
    } 
}
