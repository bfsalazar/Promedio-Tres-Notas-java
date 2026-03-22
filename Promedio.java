/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package promediotresnotas.java;

/**
 *
 * @author Usuario
 */
public class Promedio {
    
public class PromedioTresNotas {

    /**
     * Función: Calcula el promedio aritmético de tres notas enteras o decimales.
     * @param nota1 Primer valor numérico de la nota (0-10).
     * @param nota2 Segundo valor numérico de la nota (0-10).
     * @param nota3 Tercer valor numérico de la nota (0-10).
     * @return Promedio calculado como (suma de notas) / 3.
     */
    public static double calcularPromedio(double nota1, double nota2, double nota3) {
        // Cálculo directo del promedio
        double promedio = (nota1 + nota2 + nota3) / 3;
        return promedio;
    }

    public static void main(String[] args) {
        // Definimos valores preestablecidos para las notas
        double notaMatematicas = 8.5;
        double notaLenguaje = 7.2;
        double notaCiencias = 9.0;

        // Llamada a la función para obtener el resultado
        double promedioFinal = calcularPromedio(notaMatematicas, notaLenguaje, notaCiencias);

        // Mostrar resultado detallado en pantalla
        System.out.println("=====================================");
        System.out.println("DETALLE DE NOTAS Y PROMEDIO");
        System.out.println("=====================================");
        System.out.println("Nota de Matemáticas: " + notaMatematicas);
        System.out.println("Nota de Lenguaje: " + notaLenguaje);
        System.out.println("Nota de Ciencias: " + notaCiencias);
        System.out.println("-------------------------------------");
        System.out.printf("Promedio final calculado: %.2f%n", promedioFinal);
        System.out.println("=====================================");
    }
}
}
