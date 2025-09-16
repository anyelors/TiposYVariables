package es.ipartek.tiposvariables;

public class CadenasFormateo {
    public static void main(String[] args) {
        String nombre = "Lupe";
        int edad = 9;
        float altura = 1.50f;
        double cantidad = 1200.23;

        System.out.println(nombre + " tiene " + edad + " años y mide " + altura + " en cm.");

        String msj = String.format("%s tiene %d años y mide %f en cm.", nombre, edad, altura);

        System.out.println(msj);

        //Formateo de cadenas
        String cadena = "HOLA";
        System.out.printf("[%s]\n", cadena);
        //Añade espacios a la izquierda hasta alcanzar loa longitud indicada
        System.out.printf("[%10s]\n", cadena);
        //Añade espacios a la derecha hasta alcanzar loa longitud indicada
        System.out.printf("[%-10s]\n", cadena);

        //Formateo de valores enteros
        int valor = 20;
        System.out.printf("[%d]\n", valor);
        System.out.printf("[%10d]\n", valor);
        System.out.printf("[%-10d]\n", valor);

        //Formateo de valores decimales
        float decimal = 12345.123f;
        //Indicar el número de decimales de salida
        System.out.printf("[%.2f]\n", decimal);
        //Indicar el numero de decimales y millares
        System.out.printf("[%,.2f]\n", decimal);
        System.out.printf("[%,10.2f]\n", decimal);
        System.out.printf("[%,-10.2f]\n", decimal);
    }
}
