/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package solid_d_d1;

import java.util.Scanner;

/**
 *
 * @author Lenovot490
 */
public abstract class Libro {
    protected String titulo;
    protected String autor;
    protected int anio;
    
    Scanner ac=new Scanner(System.in);

    public Libro() {}

    public Libro(String titulo, String autor, int anio) {
        this.titulo = titulo;
        this.autor = autor;
        this.anio = anio;
    }

   
    public abstract void ingresarDatos();
    
}
