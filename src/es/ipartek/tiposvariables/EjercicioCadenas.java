package es.ipartek.tiposvariables;

import java.util.Scanner;

public class EjercicioCadenas {
    public static void main(String[] args) {
        //Solicitar al usuario si DNI "12345678Z" y mostrar el número y la letra por separado

        String expresionRegular = "/^[0-9]{8}[TRWAGMYFPDXBNJZSQVHLCKE]$/i";
        String dni = "";
        Scanner scan = new Scanner(System.in);

        System.out.println("Favor digite DNI");
        dni = scan.nextLine();

        if (!dni.matches(expresionRegular)){
            System.out.println("DNI NO VALIDO");
        }

        if (dni.length() != 9) {
            System.out.println("DNI NO VALIDO");
            return;
        }

        //Obtener parte numérica
        Integer numerosDni = Integer.parseInt(dni.substring(0, dni.length()-1));
        //Obtener letra
        char caracterDni = dni.charAt(dni.length()-1);

        System.out.println("["+ dni +"] DNI parte numérica: [" + numerosDni + "] Letra ["+ caracterDni +"]");

        //Validación Letra
        String letras = "TRWAGMYFPDXBNJZSQVHLCKE";
        Integer calcLetra = numerosDni % 23;
        char validaLetra = letras.charAt(calcLetra);

        StringBuilder msj = new StringBuilder();
        msj.append("*** Validación de Letra DNI ***\n");
        msj.append((caracterDni == validaLetra) ? "\tDNI Es Valido" : "\tDNI No Valido");
        msj.append("\n\tLetra Validada es ["+validaLetra+"] ");
        msj.append("\n\tLetra Digitada es ["+caracterDni+"] ");

        System.out.println(msj.toString());

    }
}
