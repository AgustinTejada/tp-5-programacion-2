/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package trabajopractico5.Ejercicio13;

/**
 *
 * @author Agustin
 */
public class GeneradorQR {
    public void generar(String valor, Usuario usuario){
        CodigoQR qr = new CodigoQR(valor);
        qr.setUsuario(usuario);
    }
}
