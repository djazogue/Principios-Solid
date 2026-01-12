/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package solid_s_d1;

/**
 *
 * @author Lenovot490
 */
public class MostrarDatos {
     public void mostrar(Libro libro) {
        System.out.println("----- DATOS DEL LIBRO -----");
        System.out.println("Titulo: " + libro.getTitulo());
        System.out.println("Autor: " + libro.getAutor());
        System.out.println("Anio: " + libro.getAnio());
        System.out.println("--------------------------");
    }  
}
