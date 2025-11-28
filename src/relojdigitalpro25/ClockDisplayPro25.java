package relojdigitalpro25;

/**
 * Reloj Digital version 12 horas
 * Lizbeth Rodriguez Avelar
 */
public class ClockDisplayPro25 
{

    private NumberDisplayPro25 hours;
    private NumberDisplayPro25 minutes;
    private String displayString; // simula la pantalla real

    /**
     * Constructor para los objetos ClockDisplay. Este constructor crea un nuevo
     * reloj inicializado con 00:00 (interno). En pantalla se verá 12:00.
     */
    public ClockDisplayPro25() 
    {
        hours = new NumberDisplayPro25(24); // 0..23
        minutes = new NumberDisplayPro25(60); // 0..59
        updateDisplay();
    }

    /**
     * Constructor para los objetos ClockDisplay. Este constructor crea un nuevo
     * reloj inicializado con la hora especificada mediante los parámetros
     * (en formato de 24 horas: 0..23).
     */
    public ClockDisplayPro25(int hour, int minute) 
    {
        hours = new NumberDisplayPro25(24);
        minutes = new NumberDisplayPro25(60);
        setTime(hour, minute);
    }

    /**
     * Este método debe invocarse una vez cada minuto - hace que la pantalla del
     * reloj avance un minuto.
     */
    public void timeTick() 
    {
        minutes.increment();
        if (minutes.getValue() == 0) // ¡ha vuelto a cero!
        { 
            hours.increment();
        }
        updateDisplay();
    }

    /**
     * Fija la hora interna del reloj con la hora y los minutos especificados
     * en formato de 24 horas (0..23).
     */
    public void setTime(int hour, int minute) 
    {
        hours.setValue(hour);
        minutes.setValue(minute);
        updateDisplay();
    }

    /**
     * Devuelve la hora actual de esta pantalla en el formato HH:MM,
     * pero con reloj de 12 horas (1..12).
     */
    public String getTime() 
    {
        return displayString;
    }

    /**
     * Actualiza la cadena interna que representa la pantalla.
     * Convierte de 0..23 a 1..12.
     */
    private void updateDisplay() 
    {
        int rawHour = hours.getValue();       // 0..23
        int displayHour = rawHour % 12;       // 0..11
        if (displayHour == 0) 
        {
            displayHour = 12;                 // 0 -> 12
        }

        // Construimos la hora siempre con dos dígitos
        String hourString = (displayHour < 10 ? "0" : "") + displayHour;

        displayString = hourString + ":" + minutes.getDisplayValue();
    }
}
