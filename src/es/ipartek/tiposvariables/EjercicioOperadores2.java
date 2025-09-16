package es.ipartek.tiposvariables;

import java.util.Scanner;

public class EjercicioOperadores2 {
    public static void main(String[] args) {
        // Aplicación pide dos temperaturas en Celsius
        // Muestre la mayor de las temperaturas en Fahrenheit
        //((Temp * 9 / 5) + 32)

        float tempCel1, tempCel2;
        float tempFah1, tempFah2;
        Scanner scan = new Scanner(System.in);

        System.out.println("Digite Temperatura Celsius 1: ");
        tempCel1 = Float.parseFloat(scan.nextLine());

        System.out.println("Digite Temperatura Celsius 2: ");
        tempCel2 = Float.parseFloat(scan.nextLine());

        tempFah1 = ((tempCel1 * (9 / 5)) + 32);
        tempFah2 = ((tempCel2 * (9 / 5)) + 32);

        System.out.println("tempFah1 = " + tempFah1);
        System.out.println("tempFah2 = " + tempFah2);

        System.out.printf("La temperatura mayor es: [%.2f] ", ((tempFah1 >= tempFah2) ? tempFah1 : tempFah2));
    }
}
