/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

/**
 *
 * @author JulianSantiagoSierra
 */

public class reto06 {

   // Variables de clase globales para el manejo del historial
   private static String[] historial = new String[50];
   private static int contadorHistorial = 0;
   private static void registrarHistorial(String operacion) {
       if (contadorHistorial < historial.length) {
           historial[contadorHistorial] = operacion;
           contadorHistorial++;
       }
   }
   // Método recursivo base de potencia
   public static int potencia(int base, int exp) {
       if (exp == 0) {
           return 1;
       }
       return base * potencia(base, exp - 1);
   }
   // Controlador para registrar una única vez el resultado de la potencia en el historial
   public static int ejecutarPotencia(int base, int exp) {
       int res = potencia(base, exp);
       registrarHistorial(base + "^" + exp + " = " + res);
       return res;
   }
   // Máximo Común Divisor mediante el algoritmo de Euclides recursivo
   public static int mcd(int a, int b) {
       if (b == 0) {
           return a;
       }
       return mcd(b, a % b);
   }
   // Controlador para registrar una única vez el MCD en el historial
   public static int ejecutarMcd(int a, int b) {
       int res = mcd(a, b);
       registrarHistorial("MCD(" + a + ", " + b + ") = " + res);
       return res;
   }
   private static boolean helperEsPrimo(int n, int divisor) {
       if (divisor * divisor > n) {
           return true;
       }
       if (n % divisor == 0) {
           return false;
       }
       return helperEsPrimo(n, divisor + 1);
   }
   public static boolean esPrimo(int n) {
       if (n <= 1) return false;
       boolean res = helperEsPrimo(n, 2);
       registrarHistorial("¿Es " + n + " primo? = " + res);
       return res;
   }
   public static void generarSerieFibonacci(int n) {
       StringBuilder sb = new StringBuilder();
       int a = 0, b = 1;
       for (int i = 0; i < n; i++) {
           sb.append(a).append(" ");
           int siguiente = a + b;
           a = b;
           b = siguiente;
       }
       System.out.println("Serie Fibonacci (" + n + " términos): " + sb.toString().trim());
       registrarHistorial("Fibonacci(" + n + ") = [" + sb.toString().trim() + "]");
   }
   public static void mostrarHistorial() {
       System.out.println("\n--- HISTORIAL DE OPERACIONES ---");
       if (contadorHistorial == 0) {
           System.out.println("No hay operaciones registradas.");
       } else {
           for (int i = 0; i < contadorHistorial; i++) {
               System.out.printf("%d. %s%n", (i + 1), historial[i]);
           }
       }
   }
   public static void probarReto6() {
       System.out.println("--- EJECUTANDO RETO 6 ---");
       ejecutarPotencia(2, 10);
       ejecutarMcd(48, 18);
       esPrimo(17);
       esPrimo(20);
       generarSerieFibonacci(8);
       mostrarHistorial();
   }
   public static void main(String[] args) {
       probarReto6();
   }
}

