package es.ipartek.tiposvariables;

import java.util.Scanner;

public class Entrada {
    public static void main(String[] args) {
        //Declaracion
        Scanner scan;
        //Instancia
        scan = new Scanner(System.in);
        //Obtener Valor
        System.out.println("Dime tu nombre: ");
        String nom = scan.nextLine();
        System.out.println("Tu nombre es: " + nom);


    }
}
