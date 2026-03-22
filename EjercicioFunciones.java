/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.ejercicio.funciones;

/**
 *
 * @author Usuario
 */

public class EjercicioFunciones {

    // Función con parámetros y retorno
    public static double calcularPromedio(double nota1, double nota2, double nota3) {
        double promedio = (nota1 + nota2 + nota3) / 3;
        return promedio;
    }

    public static void main(String[] args) {

        // Notas 
        double n1 = 8.5;
        double n2 = 9.0;
        double n3 = 7.5;

        // Llamada a la función
        double resultado = calcularPromedio(n1, n2, n3);

        // Mostrar resultado
        System.out.println("Las notas son: " + n1 + ", " + n2 + ", " + n3);
        System.out.println("El promedio es: " + resultado);
    }
}