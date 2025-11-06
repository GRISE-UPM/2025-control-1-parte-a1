package es.upm.grise.profunduzacion.cruiseController;

import es.upm.grise.profundizacion.cruiseControl.CruiseControl;
import es.upm.grise.profundizacion.cruiseControl.IncorrectSpeedSetException;
import es.upm.grise.profundizacion.cruiseControl.SpeedSetAboveSpeedLimitException;
import es.upm.grise.profundizacion.cruiseControl.Speedometer;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;
import org.mockito.Mockito;

import static org.mockito.Mockito.when;

class CruiseControlTest {

    @Test
    void workingCruiseControlTest(){
        Speedometer mockSpeedometer = Mockito.mock(Speedometer.class);
        when(mockSpeedometer.getCurrentSpeed()).thenReturn(100);

        CruiseControl cruiseControl = new CruiseControl(mockSpeedometer);

        assertNull(cruiseControl.getSpeedLimit());
        assertNull(cruiseControl.getSpeedSet());

        cruiseControl.setSpeedLimit(100);
        assertEquals(100, (int) cruiseControl.getSpeedLimit());

        cruiseControl.setSpeedSet(50);
        assertEquals(50, (int) cruiseControl.getSpeedSet());
    }

    @Test
    void negativeCruiseControlTest(){
        Speedometer mockSpeedometer = Mockito.mock(Speedometer.class);
        when(mockSpeedometer.getCurrentSpeed()).thenReturn(100);

        CruiseControl cruiseControl = new CruiseControl(mockSpeedometer);

        assertThrows(IncorrectSpeedSetException.class, ()->cruiseControl.setSpeedSet(-50));
    }

    @Test
    void greaterCruiseControlTest(){
        Speedometer mockSpeedometer = Mockito.mock(Speedometer.class);
        when(mockSpeedometer.getCurrentSpeed()).thenReturn(100);

        CruiseControl cruiseControl = new CruiseControl(mockSpeedometer);

        cruiseControl.setSpeedLimit(100);

        assertThrows(SpeedSetAboveSpeedLimitException.class, ()->cruiseControl.setSpeedSet(500));
    }
	
}
