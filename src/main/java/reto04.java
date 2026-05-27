/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

/**
 *
 * @author JulianSantiagoSierra
 */
public class reto04 {

public static void intercambiar(int[] arr, int i, int j) {
int aux = arr[i];
arr[i] = arr[j];
arr[j] = aux;
}

// Ordena el array de menor a mayor mediante el algoritmo de burbuja
public static void bubbleSort(int[] arr) {
int n = arr.length;
for (int i = 0; i < n - 1; i++) {
for (int j = 0; j < n - i - 1; j++) {
if (arr[j] > arr[j + 1]) {
intercambiar(arr, j, j + 1);
}
}
}
}

public static int busquedaLineal(int[] arr, int objetivo) {
for (int i = 0; i < arr.length; i++) {
if (arr[i] == objetivo) {
return i;
}
}
return -1;
}

// Realiza una búsqueda binaria asumiendo que el array ya está ordenado
public static int busquedaBinaria(int[] arr, int objetivo) {
int inicio = 0;
int fin = arr.length - 1;

while (inicio <= fin) {
int medio = inicio + (fin - inicio) / 2;

if (arr[medio] == objetivo) {
return medio;
}
if (arr[medio] < objetivo) {
inicio = medio + 1;
} else {
fin = medio - 1;
}
}
return -1;
}

public static void mostrarArray(int[] arr, String etiqueta) {
System.out.print(etiqueta + ": [");
for (int i = 0; i < arr.length; i++) {
System.out.print(arr[i]);
if (i < arr.length - 1) {
System.out.print(", ");
}
}
System.out.println("]");
}

public static void probarReto4() {
System.out.println("--- EJECUTANDO RETO 4 ---");
int[] datos = {25, 14, 56, 15, 36, 77, 18, 29, 49};

mostrarArray(datos, "Array Original");
System.out.println("Búsqueda lineal del 36 (antes de ordenar): Índice " + busquedaLineal(datos, 36));

bubbleSort(datos);
mostrarArray(datos, "Array Ordenado (BubbleSort)");

System.out.println("Búsqueda binaria del 36 (ordenado): Índice " + busquedaBinaria(datos, 36));
System.out.println("Búsqueda binaria del 99 (no existente): Índice " + busquedaBinaria(datos, 99));
}

public static void main(String[] args) {
probarReto4();
}
}

