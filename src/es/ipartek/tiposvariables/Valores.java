package es.ipartek.tiposvariables;

import java.sql.SQLOutput;

public class Valores {
    public static void main(String[] args) {
        //Wrapper byte
        System.out.println("Limites Byte");
        System.out.println("Maximo: " + Byte.MAX_VALUE);
        System.out.println("Mínimo: " + Byte.MIN_VALUE);
        System.out.println("Bits: " + Byte.SIZE);
        System.out.println("Bytes: " + Byte.BYTES);

        //Wrapper Short
        System.out.println("Limites Short");
        System.out.println(Short.MAX_VALUE);
        System.out.println(Short.MIN_VALUE);

        //Wrapper Int
        System.out.println("Limites Integer");
        System.out.println(Integer.MAX_VALUE);
        System.out.println(Integer.MIN_VALUE);

        //Wrapper Long
        System.out.println("Limites Long");
        System.out.println(Long.MAX_VALUE);
        System.out.println(Long.MIN_VALUE);

        //Wrapper Float
        System.out.println("Limites Float");
        System.out.println(Float.MAX_VALUE);
        System.out.println(Float.MIN_VALUE);

        //Wrapper Double
        System.out.println("Limites Double");
        System.out.println(Double.MAX_VALUE);
        System.out.println(Double.MIN_VALUE);

        //Paso valor
        int a = 10;
        int b = a; //Copia de valor

        a = 100;

        System.out.println("a = " + a);
        System.out.println("b = " + b);

        Integer num = null;
        System.out.println("num = " + num);

    }
}
