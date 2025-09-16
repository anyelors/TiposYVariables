package es.ipartek.tiposvariables;

import java.util.Scanner;

public class EjercicioCadenas2 {
    public static void main(String[] args) {

        String url = "";
        Scanner scan = new Scanner(System.in);

        System.out.println("Favor digite pagina web");
        url = scan.nextLine();

        String[] valores = url.split("\\.");

        String subDomino = valores[0];
        String dominio = valores[valores.length-1];

        String msj = (subDomino.toUpperCase().equals("WWW")) ? "URL posee www : SI" : "URL posee www : NO";
        System.out.println(msj.concat("\nExtensión de dominio: " + dominio));
    }
}
