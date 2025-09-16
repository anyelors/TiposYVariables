package es.ipartek.tiposvariables;

import java.util.Scanner;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

public class CadenasRegex {
    public static void main(String[] args) {

        String expresionRegular = "\\d+";

        String valor = "12345aS";

        //Método matches() comprueba si la cadena cumple ÍNTEGRAMENTE la expresion regular
        boolean okValor = valor.matches(expresionRegular);
        System.out.println("[" + okValor + "] Cumple la expresión regular [" + expresionRegular + "]");

        //Ejemplo de validación valor entero
        Scanner scan = new Scanner(System.in);
        System.out.println("Introduzca un valor entero");
        valor = scan.nextLine();

        if (valor.matches(expresionRegular)){
            int num = Integer.parseInt(valor);
            System.out.println("El valor indicado es: " + num);
        } else {
            System.out.println("Valor no valido");
        }

        //Ejemplo de validación valor flotante
        expresionRegular = "\\d+\\.\\d{2}";
        System.out.println("Introduzca un valor flotante");
        valor = scan.nextLine();

        if (valor.matches(expresionRegular)){
            float numF = Float.parseFloat(valor);
            System.out.println("El valor indicado es: " + numF);
        } else {
            System.out.println("Valor no valido");
        }

        String frase = "Producto1 123 Producto 456 Producto 789";
        // Define el patron de la expresion regular
        Pattern patron = Pattern.compile("\\d+");
        // Define un objeto de comprobación
        Matcher comprobador = patron.matcher(frase);
        boolean comprobacion_exacta = comprobador.matches();
        System.out.println("Comprobación exacta: " + comprobacion_exacta);

        //Obtiene aquellas partes de la frase que cumplen con la expresion regular
        while (comprobador.find()){
            String parte = comprobador.group();
            System.out.println("Valor encontrado: " + parte);
        }
    }
}
