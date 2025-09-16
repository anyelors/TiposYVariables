package es.ipartek.tiposvariables;

import java.util.Arrays;

public class CadenasMetodos {
    public static void main(String[] args) {
        String nombre = "";
        String nombre1 = "";

        //Comprobar si una cadena esta vacía
        System.out.println("["+ nombre +"] Esta vacía: " + nombre.isEmpty());

        nombre = "    ";
        //Comprueba si la cadena solo tiene espacios en blanco
        System.out.println("["+ nombre +"] Solo tiene espacios: " + nombre.isBlank());

        nombre = " Lupe   ";
        //Elimina espacios al principio y al final
        System.out.println("["+ nombre +"] Elimina espacios: [" + nombre.trim() + "]");

        nombre = "Saludos a Lupe";
        //Calcula la longitud de la cadena si esta vacía seria 0
        System.out.println("["+ nombre +"] Longitud de la cadena es: " + nombre.length());

        //Conversion de Mayúsculas / Minúsculas
        nombre = "Saludos A Lupe";
        //Convierte la cadena en Mayúsculas
        System.out.println("["+ nombre +"] Convierte la cadena a Mayúsculas: [" + nombre.toUpperCase() + "]");
        //Convierte la cadena en Minúsculas
        System.out.println("["+ nombre +"] Convierte la cadena a Minúsculas: [" + nombre.toLowerCase() + "]");

        //Metodo compareTo() ***    OJO INVESTIGAR  ***
        nombre = "Lupe";
        nombre1 = "Pepa";
        //Si orden < 0 --> nombre esta más proximo a la A que nombre1
        System.out.println("Distancia entre dos cadenas : " + nombre.compareTo(nombre1));
        //Si orden > 0 --> nombre1 esta más proximo a la Z que nombre
        System.out.println("Distancia entre dos cadenas : " + nombre1.compareTo(nombre));

        //Metodo charAt()
        nombre = "Lupe";
        char unaLetra = nombre.charAt(nombre.length() - 1);
        //Obtener carácter de una cadena según un index
        System.out.println("["+ nombre +"] Convierte la cadena a Minúsculas: [" + unaLetra + "]");

        //Obtener subcadenas
        String numCuenta = "000-12345-999";
        //Retorna todos los caracteres desde la posición indicada INCLUIDA
        System.out.println("["+ numCuenta +"] Obtiene una Subcadena: [" + numCuenta.substring(3) + "]");
        //Retorna subcadena desde la posición inicial hasta la posición final indicada (NO INCLUIDA)
        System.out.println("["+ numCuenta +"] Obtiene una Subcadena: [" + numCuenta.substring(4,9) + "]");

        //Métodos de comprobación
        nombre = "Saludo a Lupe";
        System.out.println("["+ nombre +"] Empieza con el carácteres indicados: " + nombre.startsWith("Sa"));
        System.out.println("["+ nombre +"] Termina con los carácteres indicados: " + nombre.endsWith("pe"));

        //Método de contains()
        String email = "lupe@prueba.com";
        System.out.println("["+ email +"] Contiene el carácter o subcadena indicada: " + email.contains("@"));

        //Método de remplazo
        String cifra = "123.456.789.000";
        System.out.println("["+ cifra +"] Contiene el carácter indicado: " + cifra.replace('.', ','));

        //Método búsqueda
        //Devuelve la posición de la primera aparición del carácter indicado, si el carácter no esta presente devuelve -1
        System.out.println("["+ cifra +"] Primera posición del carácter indicado: " + cifra.indexOf('.'));
        //
        System.out.println("["+ cifra +"] Posición del carácter indicado a partir de una posición indicada: "
                                          + cifra.indexOf('.', cifra.indexOf('.')+1));
        //Devuelve la posición de la última aparición del carácter indicado, si el carácter no esta presente devuelve -1
        System.out.println("["+ cifra +"] Ultima posición del carácter indicado: " + cifra.lastIndexOf ('.'));

        //Extraer una subcadena a partir de dos posiciones indicadas
        System.out.println(cifra.substring(
                cifra.indexOf('.', cifra.indexOf('.'))+1,
                cifra.indexOf('.', cifra.indexOf('.')+1)));

        //Método split
        String tiempo = "10.20.30.40";
        //Split() recibe una expresión regular y retorna un array de cadenas
        String[] valores = tiempo.split("\\.");
        String primerValor = valores[0];
        String segundoValor = valores[1];
        int cantidadValores = valores.length;

        System.out.printf("1: [%s], 2: [%s], Cantidad: [%d]\n", primerValor, segundoValor, cantidadValores);

        String valoresCadena = Arrays.toString(valores);
        System.out.printf("[%s] Fragmentado %s\n", tiempo, valoresCadena);

    }
}
