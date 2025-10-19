/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package shell;


import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Scanner;

/**
 *
 * @author gosva
 */
public class Shell {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
       
        Scanner scanner = new Scanner(System.in);
        // ArrayList para guardar los números
        List<Integer> numeros = new ArrayList<>();
        
        OrdenamientoShell shell = new OrdenamientoShell();
        
        while (true) {
           
            System.out.println("\nNumeros guardados hasta ahora: " + numeros);
            
            
            System.out.print("Ingrese un numero (o presione 'n'/Enter para terminar): ");
            String entradaUsuario = scanner.nextLine();

            // Verificamos si el usuario quiere salir
            // .trim() quita espacios en blanco al inicio y al final
            // .equalsIgnoreCase("n") compara si es "n" o "N"
            // isEmpty comprueba si esta vacio
            if (entradaUsuario.trim().isEmpty() || entradaUsuario.trim().equalsIgnoreCase("n")) {
                System.out.println("Finalizando la captura de numeros...");
                break;
            }

            // intentamos convertir su entrada en un numero
            try {
                int numero = Integer.parseInt(entradaUsuario.trim());
                numeros.add(numero); // Si se convierte, lo agregamos a la lista
            } catch (NumberFormatException e) {
                // Si el usuario escribe algo que no es un número 
                System.out.println("error: Eso no es un numero valido. intentelo de nuevo.");
            }
        }

        //mostramos el resultado final
        System.out.println("\n--- Proceso terminado ---");
        System.out.println("La lista final de numeros es: " + numeros);
        
        int [] arreglo = new int[numeros.size()];
        for(int i = 0; i<numeros.size(); i++){
            arreglo[i] = numeros.get(i);
        }
        shell.sort(arreglo);
        System.out.println("Arreglo despues de ordenar: " + Arrays.toString(arreglo));
    }
}
    

