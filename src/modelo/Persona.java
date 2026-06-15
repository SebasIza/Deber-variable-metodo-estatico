/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package modelo;

/**
 *
 * @author sebaa
 */
public class Persona {
    // Variable de INSTANCIA (Cada persona tiene su nombre propio)
    public String nombre;
    
    // Variable ESTÁTICA (Compartida por todos, el contador global)
    public static int contadorPersonas = 0;
    
    public Persona(){
        
    }

    public Persona(String nombre) {
        this.nombre = nombre;
        // Cada vez que creamos una nueva persona, sumamos al contador global
        contadorPersonas++;
    }

    // Método ESTÁTICO (Es una herramienta que no necesita un objeto para funcionar)
    public static void mostrarContador() {
        System.out.println("Total de personas creadas: " + contadorPersonas);
    }
}
