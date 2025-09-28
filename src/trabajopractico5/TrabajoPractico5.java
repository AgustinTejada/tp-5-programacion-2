/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package trabajopractico5;

import trabajopractico5.Ejercicio8.Documento;
import trabajopractico5.Ejercicio8.Usuario;
import trabajopractico5.Ejercicio8.FirmaDigital;

/**
 *
 * @author Agustin
 */
public class TrabajoPractico5 {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        Usuario u = new Usuario("Agustin","tejada@gmail.com");
        Documento doc = new Documento("titulo", "contenido", "codigo", "fecha", u);
        System.out.println("doc >> " + doc);
        
    }
    
}
