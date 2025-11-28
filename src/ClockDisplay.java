/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

/**
 *
 * @author HP
 */
public class ClockDisplay {

    private NumberDisplay hours;
    private NumberDisplay minutes;
    private String displayString; // simula la pantalla real

    /**
     * Constructor para los objetos ClockDisplay. Este constructor crea un nuevo
     * reloj inicializado con 00:00.
     */
    public ClockDisplay() {
        hours = new NumberDisplay(24);
        minutes = new NumberDisplay(60);
        updateDisplay();
    }

    /**
     * Constructor para los objetos ClockDisplay. Este constructor crea un nuevo
     * reloj inicializado con la hora especificada mediante los parámetros.
     */
    public ClockDisplay(int hour, int minute) {
        hours = new NumberDisplay(24);
        minutes = new NumberDisplay(60);
        setTime(hour, minute);
    }

    /**
     * Este método debe invocarse una vez cada minuto - hace que la pantalla del
     * reloj avance un minuto.
     */
    public void timeTick() {
        minutes.increment();
        if (minutes.getValue() == 0) { // ¡ha vuelto a cero!
            hours.increment();
        }
        updateDisplay();
    }

    /**
     * Fija la hora de la pantalla con la hora y los minutos especificados.
     */
    public void setTime(int hour, int minute) {
        hours.setValue(hour);
        minutes.setValue(minute);
        updateDisplay();
    }

    /**
     * Devuelve la hora actual de esta pantalla en el formato HH:MM.
     */
    public String getTime() {
        return displayString;
    }

    /**
     * Actualiza la cadena interna que representa la pantalla.
     */
    private void updateDisplay() {
        displayString = hours.getDisplayValue() + ":"
                + minutes.getDisplayValue();
    }

}
