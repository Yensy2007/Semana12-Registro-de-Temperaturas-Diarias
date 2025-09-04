/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.registrotemperaturas;

/**
 *
 * @author USER
 */
import java.util.Random;
public class RegistroTemperaturas {

    public static void main(String[] args) {
        
        String[] ciudades = {"Quito", "Guayaquil", "Tena", "Cuenca"};
        String[] dias = {"Lunes","Martes","Miercoles","Jueves","Viernes","Sabado","Domingo"};
        int semanas = 4;

        
        int[][][] temps = new int[ciudades.length][dias.length][semanas];

        
        Random rnd = new Random(2025); 

        for (int c = 0; c < ciudades.length; c++) {
            int min, max;
            switch (ciudades[c]) {
                case "Quito":     min = 12; max = 24; break;
                case "Guayaquil": min = 24; max = 34; break;
                case "Tena":      min = 20; max = 30; break;
                case "Cuenca":    min = 14; max = 26; break;
                default:          min = 15; max = 25;
            }
            for (int d = 0; d < dias.length; d++) {
                for (int s = 0; s < semanas; s++) {
                    temps[c][d][s] = min + rnd.nextInt(max - min + 1);
                }
            }
        }

        
        for (int c = 0; c < ciudades.length; c++) {
            System.out.println("\n=== " + ciudades[c] + " ===");
            for (int s = 0; s < semanas; s++) {
                System.out.println("Semana " + (s + 1) + ":");
                for (int d = 0; d < dias.length; d++) {
                    System.out.printf("  %-10s -> %2d C%n", dias[d], temps[c][d][s]);
                }
            }
        }

        
        System.out.println("\n--- Promedios por ciudad y semana ---");
        for (int c = 0; c < ciudades.length; c++) {          // ciudad
            for (int s = 0; s < semanas; s++) {              // semana
                int suma = 0;
                for (int d = 0; d < dias.length; d++) {      // día
                    suma += temps[c][d][s];
                }
                double promedio = (double) suma / dias.length;
                System.out.printf("Promedio de %s en la semana %d: %.2f C%n",
                        ciudades[c], (s + 1), promedio);
            }
        }
    }
}
   
