package es.upm.grise.profundizacion.cruiseControl;

public class ExcepcionesCreadas extends Exception{
    public void IncorrectSpeedsSetException(){
        System.out.println("Velocidad indicada incorrecta");
    }
    public void SpeedSetAboveSpeedLimitException(){
        System.out.println("Velocidad indicada por encima de la máxima");
    }
}
