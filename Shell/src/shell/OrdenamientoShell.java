/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package shell;

/**
 *
 * @author gosva
 */
public class OrdenamientoShell {
    
    
    public void sort(int[] arr) {
        int n = arr.length;

        // --- Bucle 1 (Reemplaza a for...gap): Controla el intervalo ---
        // Inicialización: Empezamos con un gap grande.
        int gap = n / 2;

        // Condición: El bucle se ejecuta mientras el gap sea mayor a 0.
        while (gap > 0) {

            // --- Bucle 2 (Reemplaza a for...i): Recorre el arreglo ---
            // Inicialización: Empezamos a recorrer desde la posición del gap.
            int i = gap;

            // Condición: Recorremos hasta el final del arreglo.
            while (i < n) {

                // Guardamos el valor actual que queremos posicionar.
                int temp = arr[i];
                int j = i;

                // --- Bucle 3 (Reemplaza a for...j): Compara y desplaza ---
                // Condición: Mientras no nos salgamos del arreglo Y el elemento
                // de atrás (a 'gap' de distancia) sea mayor que nuestro valor.
                while (j >= gap && arr[j - gap] > temp) {
                    
                    // Acción: Movemos el elemento más grande hacia adelante.
                    arr[j] = arr[j - gap];
                    
                    // Actualización: Damos un "salto" hacia atrás para seguir comparando.
                    j = j - gap;
                }
                
                // Al salir del bucle 'while', 'j' está en la posición correcta.
                // Insertamos el valor que guardamos en su nuevo lugar.
                arr[j] = temp;

                // Actualización del Bucle 2: Pasamos al siguiente elemento del arreglo.
                i = i + 1;
            }

            // Actualización del Bucle 1: Reducimos el gap para la siguiente pasada.
            gap = gap / 2;
        }
    }
}
