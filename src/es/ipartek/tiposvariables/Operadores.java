package es.ipartek.tiposvariables;

public class Operadores {
    public static void main(String[] args) {
        int a, b, result;
        float rf;
        boolean ok;

        //Operador asignación
        a = 10;
        b = 5;

        //Operadores aritméticos
        //Suma
        result = a + b;

        //Resta
        result = a - b;

        //multiplicación
        result = a * b;

        //Division
        result = a / b; //si dividimos enteros el resultado es un entero (no decimales)
        rf = (float) a / b;

        //Modulo
        result = a % b;

        //Prioridad de operadores
        //1. Paréntesis (): Las expresiones dentro de los paréntesis siempre se evalúan primero.
        //2. Multiplicación (*) / División (/) / Módulo (%): Se evalúan en el mismo nivel de prioridad, de izquierda a derecha.
        //3. Suma (+) / Resta (-): Se evalúan en el siguiente nivel de prioridad, también de izquierda a derecha.

        //Operadores combinados
        //el operador aritmético de primero
        a += 1; // a = a+1;
        a -= 5; // a = a-5;
        a *= 2; // a = a*2;
        a /= 5; // a = a/5;
        a %= 2; // 0 si la variable es par 1 si es impar

        //Operarios unarios
        a++;    //Incrementa el valor en 1
        a--;    //Decrementa el valor en 1

        a = 10;
        b = 0;
        b = a++;    //Notación postfija [asignación --> incremento]
        System.out.println("a = " + a);
        System.out.println("b = " + b);

        b = ++a;     //Notación prefija [incremento --> asignación]
        System.out.println("a = " + a);
        System.out.println("b = " + b);

        //Operadores relacionales
        ok = a > b; //Mayor
        ok = a >= b; //Mayor Igual
        ok = a < b; //Menor
        ok = a <= b; //Menor Igual
        ok = a == b; //Igualdad
        ok = a != b; //Distinto

        //Operadores lógicos cortocircuito
        //Conjunción AND evalúa la primera expresión si es 'False' no sigue evaluando las demás expresiones
        ok = (a >= 0) && (a <= 5);
        //Disyunción OR evalúa el primero si es 'True' no sigue evaluando las demás expresiones
        ok = (a == 2) || (a == 5);
        //Negación
        ok = !((a >= 0) && (a <= 5));

        //Operadores lógicos no cortocircuito
        //Conjunción AND evalúa todas las expresiones
        ok = (a >= 0) & (a <= 5);
        //Disyunción OR
        ok = (a == 2) | (a == 5);

        //Operador condicional ternario
        boolean activo = false;
        String estado;

        if (activo == true)
            estado = "Bueno";
        else
            estado = "Malo";

        estado = (activo) ? "Bueno" : "Malo";
        System.out.println("estado = " + estado);


    }
}
