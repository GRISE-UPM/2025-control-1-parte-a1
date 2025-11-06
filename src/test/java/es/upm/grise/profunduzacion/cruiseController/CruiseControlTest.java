package es.upm.grise.profunduzacion.cruiseController;

import static org.junit.jupiter.api.Assertions.assertAll;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import es.upm.grise.profundizacion.cruiseControl.CruiseControl;
import es.upm.grise.profundizacion.cruiseControl.IncorrectSpeedSetException;
import es.upm.grise.profundizacion.cruiseControl.SpeedSetAboveSpeedLimitException;

class CruiseControlTest {
    private final Integer speedLimit = 50;
    private CruiseControl cControl;
    @BeforeEach
    public void setUp(){
        cControl = new CruiseControl(null);
    }

    //DL - comprueba que al incializar CruiseControl los valores de speedset y speetLimit son nulas
	@Test
    public void valoresNulosTest(){
        assertAll(
            () -> {assertEquals(null, cControl.getSpeedLimit());},
            () -> {assertEquals(null, cControl.getSpeedSet());});
    }

    //DL - comprueba que lanza mensaje cuando speedSet es cero o negativa
    @Test
    public void incorrectSpeedSetTest(){
        final Integer speedNegativo = -10;
        final Integer speedCero = 0;
        assertAll(
            () -> {assertThrows(IncorrectSpeedSetException.class, () -> {cControl.setSpeedSet(speedNegativo);});},
            () -> {assertThrows(IncorrectSpeedSetException.class, () -> {cControl.setSpeedSet(speedCero);});});
    }

    //DL - comprueba que lanza mensaje cuando speedSet supera al speedLimit
    @Test
    public void speedSetAboveSpeedLimitTest(){
        final Integer speedSet = 60;
        cControl.setSpeedLimit(speedLimit);
        assertThrows(SpeedSetAboveSpeedLimitException.class, () -> {cControl.setSpeedSet(speedSet);});
    }

    //DL - comprueba que speedSet se puede configurar correctamente
    @Test
    public void speedSetCorrectTest() throws IncorrectSpeedSetException, SpeedSetAboveSpeedLimitException{
        final Integer speedSet = 40;
        cControl.setSpeedSet(speedSet);
        assertEquals(speedSet, cControl.getSpeedSet());
    }
}
