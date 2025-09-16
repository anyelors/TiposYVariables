package es.ipartek.tiposvariables;

import java.util.Scanner;

public class EjercicioEnvolvente1 {
    public static void main(String[] args) {
        Scanner scan;
        scan = new Scanner(System.in);

        System.out.println("Ingresa tu nombre: ");
        String nombre = scan.nextLine();

        System.out.println("Ingresa tu edad: ");
        String vEdad = scan.nextLine();
        int edad = Integer.parseInt(vEdad);
        edad ++;
        System.out.println("Tu nombre es ["+nombre+"] y el año entrante tendrás ["+edad+"] años");

        System.out.println("Ingresa tu nombre 2: ");
        String nombre1 = scan.nextLine();

        System.out.println("Ingresa tu edad 2: ");
        int edad1  = scan.nextInt();
        edad1 ++;
        System.out.println("Tu nombre es ["+nombre+"] y el año entrante tendrás ["+edad1+"] años");

        scan.close();
    }
}
