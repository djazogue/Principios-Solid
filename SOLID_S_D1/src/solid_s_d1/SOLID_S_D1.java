/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package solid_s_d1;

/**
 *
 * @author Lenovot490
 */
public class SOLID_S_D1 {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        // TODO code application logic here
        Libro libro = new Libro();
        IngresarDatos ingresar = new IngresarDatos();
        ingresar.ingresarDatos(libro);
        MostrarDatos mostrar= new MostrarDatos();
        mostrar.mostrar(libro);
        GuardarLibro guardar = new GuardarLibro();
        guardar.guardar(libro);
    }
    
}
