package es.ipartek.tiposvariables;

import java.util.Scanner;

public class EjercicioCadenas3 {
    public static void main(String[] args) {
        String nombreCompleto = "";
        Scanner scan = new Scanner(System.in);

        System.out.println("Favor nombre completo");
        nombreCompleto = scan.nextLine();

        String[] valores = nombreCompleto.split("\\s+");

        String nombre = valores[0];
        char primeraLetraNombre = nombre.toUpperCase().charAt(0);
        String apellido = valores[1];
        String apeFormato = apellido.substring(0,1).toUpperCase() + apellido.substring(1).toLowerCase();

        System.out.println(primeraLetraNombre +"."+apeFormato);
    }
}
