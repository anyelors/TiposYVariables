package es.ipartek.tiposvariables;

public class Cadenas {
    public static void main(String[] args) {

        //Tipo por valor
        int x = 10;

        //Los String SON INMUTABLES
        //Declaración de Cadenas
        //Tipo por referencia
        String nom;
        nom = "Lupe";
        nom = new String("Lupe");

        //Concatenación (Los string son Inmutables y genera un espacio en memoria nuevo)
        System.out.println("*** CONCATENACIÓN ***");
        String saludo = "Hola";
        System.out.println(saludo + " " + nom);

        saludo = saludo + nom;
        System.out.println("saludo = " + saludo);

        String mensaje = "";
        mensaje = mensaje.concat("Hola").concat("estamos").concat("aprendiendo Java");
        System.out.println("mensaje = " + mensaje);

        System.out.println('\n');

        //Comparación
        System.out.println("*** COMPARACIÓN ***");
        String identificar1 = "Lupe";
        String identificar2 = new String("Lupe");

        System.out.println(System.identityHashCode(identificar1));
        System.out.println(System.identityHashCode(identificar2));

        System.out.println("Comparación == Compara referencias");
        System.out.println(identificar1 == identificar2);
        System.out.println("Comparación Método equals() Compara valores");
        System.out.println(identificar1.equals(identificar2));

        String identificar3 = "Lupe";
        String identificar4 = identificar3; //Está asignando el valor de la referencia no el valor de la variable

        System.out.println(System.identityHashCode(identificar3));
        System.out.println(System.identityHashCode(identificar4));

        System.out.println("Comparación == Compara referencias");
        System.out.println(identificar3 == identificar4);
        System.out.println("Comparación Método equals() Compara valores");
        System.out.println(identificar3.equals(identificar4));

        String identificar5 = "Lupe";
        String identificar6 = "LUPE";
        System.out.println("Comparación Método equals() Compara valores case-sensitive");
        System.out.println(identificar5.equals(identificar6));
        System.out.println("Comparación Método equalsIgnoreCase() Compara valores ignora case-sensitive");
        System.out.println(identificar5.equalsIgnoreCase(identificar6));

        System.out.println('\n');

        //StringBuilder equivale a un String pero dinámico
        System.out.println("Clase StringBuilder");
        StringBuilder chr = new StringBuilder();
        chr.append("Hola ").append("a todos ").append("estamos en Java");
        System.out.println(chr); //Imprime el Object
        System.out.println(chr.toString()); //Imprime el String

        System.out.println('\n');

        //Caracteres de escape
        // \n -> Salto de lines
        // \t -> Tab
        System.out.println("Caracteres de escape");
        String cadena = "Hola \na todos \nen JAVA";
        System.out.println(cadena);

        System.out.println('\n');

        cadena = """
                Hola 
                estamos saludando
                a Lupe
                """;
        System.out.println(cadena);
    }
}
