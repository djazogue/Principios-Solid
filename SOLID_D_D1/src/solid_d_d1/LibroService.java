/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package solid_d_d1;

/**
 *
 * @author Lenovot490
 */
public class LibroService {
    private IGuardarLibro guardarLibro;

    public LibroService(IGuardarLibro guardarLibro) {
        this.guardarLibro = guardarLibro;
    }

    public void procesarLibro(Libro libro) {

        libro.ingresarDatos();

        guardarLibro.guardar(libro);

        if (libro instanceof MostrarDatos) {
            ((MostrarDatos) libro).mostrar(libro);
        }

        if (libro instanceof IVerificar) {
            ((IVerificar) libro).verificar(libro);
        }
    }  

}
    

