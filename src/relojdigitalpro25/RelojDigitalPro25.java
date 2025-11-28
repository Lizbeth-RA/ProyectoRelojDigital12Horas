package relojdigitalpro25;

import java.util.Scanner;

/**
 * Version de 12 horas del proyecto RelojDigital
 * Lizbeth Rodriguez Avelar
 */
public class RelojDigitalPro25 {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) 
    {
        ClockDisplayPro25 reloj = new ClockDisplayPro25();

        System.out.println("Hora inicial:");
        System.out.println(reloj.getTime());  // Debe mostrar 12:00

        System.out.println("\nAvanzando 5 minutos...");
        for(int i = 0; i < 5; i++) {
            reloj.timeTick();
        }
        System.out.println("Hora actual: " + reloj.getTime());

        System.out.println("\nProbando cambio a 1:00 AM...");
        reloj.setTime(1, 0);
        System.out.println("Hora: " + reloj.getTime());  // 01:00

        System.out.println("\nProbando cambio a 12:00 PM...");
        reloj.setTime(12, 0);
        System.out.println("Hora: " + reloj.getTime());  // 12:00

        System.out.println("\nProbando cambio a 13:30 (1:30 PM)...");
        reloj.setTime(13, 30);
        System.out.println("Hora: " + reloj.getTime());  // 01:30

        System.out.println("\nProbando cambio a 23:59...");
        reloj.setTime(23, 59);
        System.out.println("Hora: " + reloj.getTime());  // 11:59

        System.out.println("\nAvanzando 2 minutos...");
        reloj.timeTick(); // debe ir a 12:00
        System.out.println("Hora: " + reloj.getTime());

        reloj.timeTick(); // debe ir a 12:01
        System.out.println("Hora: " + reloj.getTime());
    }
}
