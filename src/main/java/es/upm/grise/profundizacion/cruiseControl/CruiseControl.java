package es.upm.grise.profundizacion.cruiseControl;

public class CruiseControl {
	
	@SuppressWarnings("unused")
	private Speedometer speedometer;
	private Integer speedSet;
	private Integer speedLimit;

	/*
	 * Constructor
	 */
	public CruiseControl(Speedometer speedometer) {
		// Inicializacion con valores establecidos
		this.speedometer = speedometer;
		
		// Ambos valores son inicializados a null
		this.speedSet = null;
		this.speedLimit = null;
	}
	
	/*
	 * Method to code
	 */
	public void setSpeedSet(int speedSet) throws IncorrectSpeedSetException, SpeedSetAboveSpeedLimitException {
		// Comprobamos si la velocidad es valida
		if (speedSet <= 0) {
			// En caso de ser negativa o 0 lanzamos excepcion
			throw new IncorrectSpeedSetException();
		}
		
		// Comprobamos si el conductor ha establecido un limite
		Integer currentSpeedLimit = getSpeedLimit();
		if (currentSpeedLimit != null && speedSet > currentSpeedLimit) {
			// En caso de existir un limite, e intentar superarlo lanzamos excepcion
			throw new SpeedSetAboveSpeedLimitException();
		}
		else {
			// Establecemos la nueva velocidad objetivo
			this.speedSet = speedSet;
		}
	}

	/*
	 * Other setters & getters
	 */
	public Integer getSpeedLimit() {
		return speedLimit;
	}

	public void setSpeedLimit(Integer speedLimit) {
		this.speedLimit = speedLimit;
	}

	public Integer getSpeedSet() {
		return speedSet;
	}
	
}
