package es.ipartek.tiposvariables;

import java.util.Scanner;

public class EjercicioOperadores1 {
    public static void main(String[] args) {
        //Aplicación solícita un valor numérico entero
        //Aplicación muestra:
        //EL AGUA ESTÁ HELADA
        //EL AGUA ESTÁ LÍQUIDA
        //EL AGUA ESTÁ HIRVIENDO

        int temperatura;
        String msg;
        Scanner scan = new Scanner(System.in);

        System.out.println("Indica la temperatura: ");
        temperatura = scan.nextInt();
        scan.nextLine();

        //-------------------------------------------------------
        msg = (temperatura < 0) ? "EL AGUA ESTÁ HELADA" :
                (temperatura >= 0 && temperatura <= 100) ? "EL AGUA ESTÁ LÍQUIDA" : "EL AGUA ESTÁ HIRVIENDO";

        System.out.println(msg);
        //-------------------------------------------------------
        System.out.println('\n');

        boolean helada = temperatura < 0;
        boolean liquida = temperatura >= 0 && temperatura <= 100;
        boolean hirviendo = temperatura > 100;

        System.out.println("EL AGUA ESTÁ HELADA " + ((helada) ? "SI" : "NO"));
        System.out.println("EL AGUA ESTÁ LÍQUIDA " + ((liquida) ? "SI" : "NO"));
        System.out.println("EL AGUA ESTÁ HIRVIENDO " + ((hirviendo) ? "SI" : "NO"));

    }
}
