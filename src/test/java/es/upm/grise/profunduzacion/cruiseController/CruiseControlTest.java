package es.upm.grise.profunduzacion.cruiseController;
import static org.junit.jupiter.api.Assertions.*;
import es.upm.grise.profundizacion.cruiseControl.CruiseControl;
import es.upm.grise.profundizacion.cruiseControl.Speedometer;
import org.junit.jupiter.api.Test;

class CruiseControlTest {

    @Test
    public void getVelocidadCorrecta(){
        CruiseControl.setSpeedSet(90);
        assertEquals(90,CruiseControl.getSpeedSet(),"la velocidad indicada no es 90");
    }

    @Test
    public void getVelocidadNegatica(){
        CruiseControl.setSpeedSet(-90);
        assertEquals(null,CruiseControl.getSpeedSet(),"la velocidad indicada es negativa");

    }

    @Test
    public void getVelocidadMayorQueLaMaxima(){
        CruiseControl.setSpeedLimit(80)
        CruiseControl.setSpeedSet(100);
        assertEquals(null,CruiseControl.getSpeedSet(),"la velocidad indicada es mayor que la maxima");
    }
}
