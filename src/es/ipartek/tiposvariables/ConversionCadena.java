package es.ipartek.tiposvariables;

public class ConversionCadena {
    public static void main(String[] args) {
        //Declaración de una cadena
        String nombre = "Lupe";
        String nombre1 = nombre;

        nombre = "Pepa";

        System.out.println("nombre = " + nombre);
        System.out.println("nombre1 = " + nombre1);

        //Conversion de cadena a tipo primitivo
        String valor = "105";
        int valorNum = Integer.parseInt(valor);
        System.out.println("valorNum = " + valorNum);

        //Conversion de Tipo Primitivo a cadena
        String valorCadena = String.valueOf(valorNum);
        System.out.println("valorCadena = " + valorCadena);


    }
}
