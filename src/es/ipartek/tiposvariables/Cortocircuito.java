package es.ipartek.tiposvariables;

public class Cortocircuito {

    public static boolean check(){
        System.out.println("VALIDADO...");
        return true;
    }

    public static void main(String[] args) {
        boolean ok;
        boolean activo = true;

        ok = activo && check();
        System.out.println("ok = " + ok);

        System.out.println('\n');

        System.out.println("Con Cortocircuito OR");
        ok = activo || check();
        System.out.println("ok = " + ok);

        System.out.println("Sin Cortocircuito OR");
        ok = activo | check();
        System.out.println("ok = " + ok);

        System.out.println('\n');

        activo = false;

        System.out.println("Con Cortocircuito AND");
        ok = activo && check();
        System.out.println("ok = " + ok);

        System.out.println("Sin Cortocircuito AND");
        ok = activo & check();
        System.out.println("ok = " + ok);

    }
}
