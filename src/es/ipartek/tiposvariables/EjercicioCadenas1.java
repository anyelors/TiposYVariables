package es.ipartek.tiposvariables;

import java.text.DecimalFormat;
import java.util.Scanner;

public class EjercicioCadenas1 {
    public static void main(String[] args) {
        //Solicitar cadena con una hora 13:45:23
        //Mostrar la cantidad de segundos totales
        //(HH * 3600) + (MM * 60) + SS

        String time = "";
        Scanner scan = new Scanner(System.in);

        System.out.println("Digite el tiempo formato [HH:MM:SS]");
        time = scan.nextLine();

        String[] arrayTime = time.split("\\:");
        int hh = Integer.parseInt(arrayTime[0]);
        int mm = Integer.parseInt(arrayTime[1]);
        int ss = Integer.parseInt(arrayTime[2]);

        if (arrayTime.length != 3) {
            System.out.println("FORMATO DE HORAS INGRESADAS INCORRECTO");
            return;
        }

        int totalSegundos = ((hh * 3600) + (mm * 60) + ss);

        DecimalFormat myFormatter = new DecimalFormat();
        String output = myFormatter.format(totalSegundos);

        System.out.printf("las horas ingresadas [%s] son un total de [%s] segundos", time, output);
    }

}
