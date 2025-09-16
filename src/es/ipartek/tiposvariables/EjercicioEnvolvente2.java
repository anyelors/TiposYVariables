package es.ipartek.tiposvariables;

import java.util.Scanner;

public class EjercicioEnvolvente2 {
    public static void main(String[] args) {
        int num1, num2;
        double valorDiv;
        Scanner scan = new Scanner(System.in);

        System.out.println("Digite primer numero: ");
        num1 = scan.nextInt();

        scan.nextLine();

        System.out.println("Digite segundo numero: ");
        num2 = scan.nextInt();

        if (num2 != 0) {
            valorDiv = (double) num1 / num2;
            System.out.println("La division es: " + valorDiv);
        } else {
            System.out.println("No se puede dividir por 0");
        }

    }
}
