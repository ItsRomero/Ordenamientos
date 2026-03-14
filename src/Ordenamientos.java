package Metodos_Ordenamiento;

import java.util.Scanner;

public class Ordenamientos {

    // Método Selection Sort (selección)
    public static void seleccion(int[] numeros) {

        for (int i = 0; i < numeros.length - 1; i++) {

            int posicionMin = i; // Guardamos la posición del número menor

            for (int j = i + 1; j < numeros.length; j++) {

                // Buscamos el número más pequeño
                if (numeros[j] < numeros[posicionMin]) {
                    posicionMin = j;
                }
            }

            // Intercambiamos los números
            int aux = numeros[i];
            numeros[i] = numeros[posicionMin];
            numeros[posicionMin] = aux;
        }
    }

    // Método Bubble Sort (burbuja)
    public static void burbuja(int[] numeros) {

        for (int i = 0; i < numeros.length - 1; i++) {

            for (int j = 0; j < numeros.length - 1; j++) {

                // Si el número actual es mayor al siguiente, se intercambian
                if (numeros[j] > numeros[j + 1]) {

                    int aux = numeros[j];
                    numeros[j] = numeros[j + 1];
                    numeros[j + 1] = aux;

                }
            }
        }
    }

    // Método Insertion Sort (inserción)
    public static void insercion(int[] numeros) {

        for (int i = 1; i < numeros.length; i++) {

            int valor = numeros[i]; // Número que vamos a ordenar
            int posicion = i - 1;

            // Movemos los números mayores hacia la derecha
            while (posicion >= 0 && numeros[posicion] > valor) {

                numeros[posicion + 1] = numeros[posicion];
                posicion--;
            }

            // Insertamos el número en su posición correcta
            numeros[posicion + 1] = valor;
        }
    }

    // Método Merge Sort
    public static void mergeSort(int[] numeros, int inicio, int fin) {

        if (inicio < fin) {

            int medio = (inicio + fin) / 2;

            // Dividimos el arreglo en dos partes
            mergeSort(numeros, inicio, medio);
            mergeSort(numeros, medio + 1, fin);

            // Unimos las partes ordenadas
            merge(numeros, inicio, medio, fin);
        }
    }

    // Método para unir los arreglos
    public static void merge(int[] numeros, int inicio, int medio, int fin) {

        int tamaño1 = medio - inicio + 1;
        int tamaño2 = fin - medio;

        int[] izquierda = new int[tamaño1];
        int[] derecha = new int[tamaño2];

        // Copiamos los datos en los arreglos temporales
        for (int i = 0; i < tamaño1; i++)
            izquierda[i] = numeros[inicio + i];

        for (int j = 0; j < tamaño2; j++)
            derecha[j] = numeros[medio + 1 + j];

        int i = 0, j = 0, k = inicio;

        // Comparamos los elementos de ambos arreglos
        while (i < tamaño1 && j < tamaño2) {

            if (izquierda[i] <= derecha[j]) {
                numeros[k] = izquierda[i];
                i++;
            } else {
                numeros[k] = derecha[j];
                j++;
            }

            k++;
        }

        // Copiamos los elementos restantes
        while (i < tamaño1) {
            numeros[k++] = izquierda[i++];
        }

        while (j < tamaño2) {
            numeros[k++] = derecha[j++];
        }
    }

    // Método Quick Sort
    public static void quickSort(int[] numeros, int inicio, int fin) {

        if (inicio < fin) {

            int pivote = dividir(numeros, inicio, fin);

            // Ordenamos los lados del pivote
            quickSort(numeros, inicio, pivote - 1);
            quickSort(numeros, pivote + 1, fin);
        }
    }

    // Método para dividir el arreglo usando un pivote
    public static int dividir(int[] numeros, int inicio, int fin) {

        int pivote = numeros[fin]; // Tomamos el último número como pivote
        int i = inicio - 1;

        for (int j = inicio; j < fin; j++) {

            // Si el número es menor que el pivote lo movemos
            if (numeros[j] < pivote) {

                i++;

                int aux = numeros[i];
                numeros[i] = numeros[j];
                numeros[j] = aux;
            }
        }

        // Colocamos el pivote en su posición correcta
        int aux = numeros[i + 1];
        numeros[i + 1] = numeros[fin];
        numeros[fin] = aux;

        return i + 1;
    }

    // Método para mostrar el arreglo
    public static void mostrar(int[] numeros) {

        for (int n : numeros) {
            System.out.print(n + " ");
        }

        System.out.println();
    }

    public static void main(String[] args) {

        Scanner teclado = new Scanner(System.in);

        // Pedimos la cantidad de números
        System.out.println("Cantidad de números:");
        int cantidad = teclado.nextInt();

        int[] numeros = new int[cantidad];

        // Pedimos los números al usuario
        System.out.println("Ingrese los números:");

        for (int i = 0; i < cantidad; i++) {
            numeros[i] = teclado.nextInt();
        }

        // Menú de métodos de ordenamiento
        System.out.println("\nMétodo de ordenamiento");
        System.out.println("1. Selection");
        System.out.println("2. Burbuja");
        System.out.println("3. Inserción");
        System.out.println("4. Merge");
        System.out.println("5. Quick");

        int opcion = teclado.nextInt();

        switch (opcion) {

            case 1:
                seleccion(numeros);
                break;

            case 2:
                burbuja(numeros);
                break;

            case 3:
                insercion(numeros);
                break;

            case 4:
                mergeSort(numeros, 0, numeros.length - 1);
                break;

            case 5:
                quickSort(numeros, 0, numeros.length - 1);
                break;

            default:
                System.out.println("Opción inválida");
        }

        // Mostramos el arreglo ya ordenado
        System.out.println("Arreglo ordenado:");
        mostrar(numeros);
    }
}