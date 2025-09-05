

package com.mycompany.temperatura;


public class Temperatura {

    public static void main(String[] args) {
        // Registro de temperaturas diarias con una matriz 3D

        // Dimensiones:
        // [ciudad][semana][día]
        // Ciudades: Esmeraldas, Pedernales
        // Días: Lunes a Domingo
        // Semanas: 2 semanas de ejemplo

        String[] ciudades = {"Esmeraldas", "Pedernales"};

        int[][][] temperaturas = {
            {   // Esmeraldas
                {28, 29, 30, 31, 29, 28, 30}, // Semana 1
                {27, 28, 29, 30, 31, 30, 29}  // Semana 2
            },
            {   // Pedernales
                {26, 27, 28, 29, 28, 27, 26}, // Semana 1
                {25, 26, 27, 28, 29, 28, 27}  // Semana 2
            }
        };

        for (int i = 0; i < ciudades.length; i++) {
            System.out.println("Promedios de " + ciudades[i] + ":");
            for (int j = 0; j < temperaturas[i].length; j++) {
                int suma = 0;
                for (int k = 0; k < temperaturas[i][j].length; k++) {
                    suma += temperaturas[i][j][k];
                }
                double promedio = suma / 7.0;
                System.out.println("  Semana " + (j + 1) + ": " + promedio + " °C");
            }
        }
    }
}
