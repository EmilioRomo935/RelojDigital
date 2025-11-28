/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */

/**
 *
 * @author HP
 */
public class RelojDigital {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
       // Crear objeto ClockDisplay
        ClockDisplay reloj = new ClockDisplay();

        // Mostrar hora inicial
        System.out.println("Hora inicial: " + reloj.getTime());

        // Establecer la hora a 01:00 usando setTime
        reloj.setTime(1,0);

        // Mostrar la nueva hora
        System.out.println( reloj.getTime());
    }

}
