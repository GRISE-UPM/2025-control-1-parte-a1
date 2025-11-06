package es.upm.grise.profundizacion.cruiseControl;

public class IncorrectSpeedSetException extends Exception{
    public IncorrectSpeedSetException(){
        super("La velocidad a mantener no puede ser cero o negativa");
    }
}
