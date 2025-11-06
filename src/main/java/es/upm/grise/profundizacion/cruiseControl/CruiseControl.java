package es.upm.grise.profundizacion.cruiseControl;

public class CruiseControl extends ExcepcionesCreadas{
	
	@SuppressWarnings("unused")
	private Speedometer speedometer;
	private Integer speedSet;
	private Integer speedLimit;

	/*
	 * Constructor
	 */
	public CruiseControl(Speedometer speedometer) {
		
		this.speedometer = speedometer;
		this.speedSet=null;
		this.speedLimit=null;

	}
	
	/*
	 * Method to code
	 */
	public void setSpeedSet(int speedSet) extends ExcepcionesCreadas{
		if(speedSet>0){
			if(speedSet<=speedLimit){
				speedSet=this.speedSet;
			}else{
				throw new SpeedSetAboveSpeedLimitException();
				}
			}
		}else{
		throw new IncorrectSpeedsSetException();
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
