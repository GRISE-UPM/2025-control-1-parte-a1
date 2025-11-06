package es.upm.grise.profunduzacion.cruiseController;

import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.mockito.Mockito.mock;
import static org.mockito.Mockito.when;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import es.upm.grise.profundizacion.cruiseControl.CruiseControl;
import es.upm.grise.profundizacion.cruiseControl.IncorrectSpeedSetException;
import es.upm.grise.profundizacion.cruiseControl.SpeedSetAboveSpeedLimitException;
import es.upm.grise.profundizacion.cruiseControl.Speedometer;

class CruiseControlTest {
	private CruiseControl cc;
	
	@BeforeEach
	public void testSetUp() {
		// Hacemos mock de un objeto de tipo Speedometer 
		Speedometer spdMock = mock(Speedometer.class);
		
		// Establecemos que devuelva 100 (kmh)
		when(spdMock.getCurrentSpeed()).thenReturn(100);
		
		// Creamos el objeto de tipo CruiseControl con el Speedometer recien creado
		cc = new CruiseControl(spdMock);
		
		// Comprobamos que la inicializacion de los valores sea correcta
		assertEquals(cc.getSpeedLimit(), null);
		assertEquals(cc.getSpeedSet(), null);
	}
	
	/**
	 * Test para comprobar si se lanzan correctamente las excepciones
	 * "IncorrectSpeedSetException" del metodo "setSpeedSet(int)"
	 */
	@Test
	public void testIncorrectSpeedSetException() {
		// Comprobamos que se lanza correctamente si se introduce 0
		assertThrows(IncorrectSpeedSetException.class, () -> {
			cc.setSpeedSet(0);
		});
		
		// Comprobamos que se lanza correctamente si se introduce un numero negativo
		assertThrows(IncorrectSpeedSetException.class, () -> {
			cc.setSpeedSet(-10);
		});
	}
	
	/**
	 * Test para comprobar si se lanzan correctamente las excepciones
	 * "SpeedSetAboveSpeedLimitException" del metodo "setSpeedSet(int)"
	 */
	@Test
	public void testSpeedSetAboveSpeedLimitException() {
		// Establecemos limite de 120
		cc.setSpeedLimit(120);
		
		// Comprobamos que se lanza correctamente si se introduce 130 con limite 120
		assertThrows(SpeedSetAboveSpeedLimitException.class, () -> {
			cc.setSpeedSet(130);
		});
	}
	
	/**
	 * Test para comprobar si se introduce bien la velocidad
	 * bajo condiciones normales del metodo "setSpeedSet(int)"
	 * @throws SpeedSetAboveSpeedLimitException 
	 * @throws IncorrectSpeedSetException 
	 */
	@Test
	public void testSpeedSet() throws IncorrectSpeedSetException, SpeedSetAboveSpeedLimitException {		
		// Ponemos de limite 120
		cc.setSpeedLimit(120);
		
		// Establecemos velocidad menor (90)
		cc.setSpeedSet(90);
		
		// Comprobamos que los valores de limite y speedSet son los esperados
		assertEquals(120, cc.getSpeedLimit());
		assertEquals(90, cc.getSpeedSet());
	}
}
