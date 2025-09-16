package es.ipartek.tiposvariables;

public class Primitivos {
    public static void main(String[] args) {
        //Declaración
        boolean esCorrecto;
        //Asignación
        esCorrecto = true;

        //Declaración y Asignación
        int num = 1;

        //Tipos primitivos Numéricos Enteres
        // byte --> 8 bits
        byte miVariableByte = 127;
        // short --> 16 bits
        short miVariableShort = 23767;
        // int --> 32 bits
        int miVariableInt = 2147483647;
        // long --> 64 bits
        long miVariableLong = 9223372036854775807L;

        //Numéricos Decimales
        // float --> 32 bits
        float miVariableFloat = 3.1416f;
        // double --> 64 bits
        double miVariableDouble = 4.7029235E3;

        //Carácter
        char letra = 'L';
        char escape = '\n';
        char miVariableChar3 = '\u0021';

        //Boolean
        boolean activo = true;
        int num1 = 10;
        int num2 = 15;
        activo = (num1 == num2);
        System.out.println("activo = " + activo);

        //Conversiones implícitas
        // byte --> short --> int --> long
        // float --> double
        int a = 10;
        int b = a;
        //short c = a; //Error

        //Conversiones explicitas
        // long --> int --> short --> byte
        short c = (short) a;
    }
}
