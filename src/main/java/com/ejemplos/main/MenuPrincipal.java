package com.ejemplos.main;

import com.ejemplos.operadores.Ejemplo1; // Conexión con tu clase de operadores
import java.util.Scanner;

public class MenuPrincipal {
  public static void main(String[] args) {
    Scanner entrada = new Scanner(System.in);
    int opcion;
    boolean salir = false;

    while (!salir) {
      System.out.println("\n====================================");
      System.out.println("   GESTOR DE EJERCICIOS - RACAZA1   ");
      System.out.println("====================================");
      System.out.println("1. Ejecutar Ejemplo 1 (Operadores)");
      System.out.println("0. Salir del sistema");
      System.out.print("\nSelecciona una opción: ");

      // Validamos que el usuario ingrese un número
      if (entrada.hasNextInt()) {
        opcion = entrada.nextInt();

        switch (opcion) {
          case 1:
            // Instanciamos y ejecutamos tu código corregido
            Ejemplo1 ej1 = new Ejemplo1();
            ej1.ejecutar();
            break;
          case 0:
            System.out.println("Finalizando programa. ¡Buen trabajo hoy!");
            salir = true;
            break;
          default:
            System.out.println("Opción no disponible. Intenta de nuevo.");
        }
      } else {
        System.out.println("Error: Por favor, ingresa un número válido.");
        entrada.next(); // Limpiamos el error para no entrar en bucle infinito
      }
    }
  }
}