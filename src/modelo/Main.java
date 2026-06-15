/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package modelo;

/**
 *
 * @author sebaa
 */
public class Main {
    public static void main(String[] args) {
        //Usamos el método estático sin crear ningún objeto todavía
        Persona.mostrarContador(); // Imprimirá: 0

        //Creamos objetos
        Persona p1 = new Persona("Ana");
        Persona p2 = new Persona("Luis");

        //Volvemos a llamar al método estático
        //El contador se actualiza automáticamente para todos
        System.out.println("Despues de crear personas");
        Persona.mostrarContador();
        
        //Acceso directo a la variable estática
        System.out.println("El numero actual es: " + Persona.contadorPersonas);
    }
}
