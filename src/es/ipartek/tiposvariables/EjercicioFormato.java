package es.ipartek.tiposvariables;

import java.util.Scanner;

public class EjercicioFormato {
    public static void main(String[] args) {
        //La aplicación solicita un nombre, un entero, y un decimal
        // 'Lupe 12 1200.12'
        //La aplicación muestra
        //    NOMBRE|      EDAD|              MONEDA|

        String cadena = "";
        Scanner scan = new Scanner(System.in);
        System.out.println("Digite cade solicitada Nombre Edad Moneda");
        cadena = scan.nextLine();

        String [] valores = cadena.split("\\s+");
        String nombre = valores[0];
        int edad = Integer.parseInt(valores[1]);
        float moneda = Float.parseFloat(valores[2]);

        System.out.printf("|%10s|%10s|%20s|\n", "NOMBRE", "EDAD", "MONEDA");
        System.out.printf("|%10s|%10d|%,20.2f|", nombre, edad, moneda);

    }
}
