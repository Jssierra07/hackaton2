/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

/**
 *
 * @author JulianSantiagoSierra
 */
public class reto02 {
   public static double calcularPromedio(int[] notas) {
       int suma = 0;
       for (int nota : notas) {
           suma += nota;
       }
       return (double) suma / notas.length;
   }
   public static int buscarMaximo(int[] notas) {
       int max = notas[0];
       for (int nota : notas) {
           if (nota > max) {
               max = nota;
           }
       }
       return max;
   }
   public static int buscarMinimo(int[] notas) {
       int min = notas[0];
       for (int nota : notas) {
           if (nota < min) {
               min = nota;
           }
       }
       return min;
   }
   public static int contarAprobados(int[] notas, int notaMinima) {
       int aprobados = 0;
       for (int nota : notas) {
           if (nota >= notaMinima) {
               aprobados++;
           }
       }
       return aprobados;
   }
   public static void mostrarReporte(String[] nombres, int[] notas) {
       System.out.printf("%-15s %-7s %-10s%n", "Nombre", "Nota", "Estado");
       System.out.println("------------------------------------");
       for (int i = 0; i < nombres.length; i++) {
           String estado = (notas[i] >= 60) ? "Aprobado" : "Reprobado"; // Base 60 para aprobar
           System.out.printf("%-15s %-7d %-10s%n", nombres[i], notas[i], estado);
       }
   }
   public static void probarReto2() {
       System.out.println("--- EJECUTANDO RETO 2 ---");
       String[] estudiantes = {"Julian", "Sergio", "Alisson", "Carlos", "Maria"};
       int[] notas = {85, 45, 92, 58, 70};
       mostrarReporte(estudiantes, notas);
       System.out.printf("%nPromedio del grupo: %.2f%n", calcularPromedio(notas));
       System.out.println("Nota más alta: " + buscarMaximo(notas));
       System.out.println("Nota más baja: " + buscarMinimo(notas));
       System.out.println("Cantidad de aprobados (Base 60): " + contarAprobados(notas, 60));
   }
   public static void main(String[] args) {
       probarReto2();
   }
}

