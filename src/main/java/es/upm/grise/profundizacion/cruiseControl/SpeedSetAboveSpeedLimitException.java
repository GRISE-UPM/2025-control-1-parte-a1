package es.upm.grise.profundizacion.cruiseControl;

public class SpeedSetAboveSpeedLimitException extends Exception {
    public SpeedSetAboveSpeedLimitException(){
        super("La velocidad a mantener es superior al límite máximo");
    }
}
