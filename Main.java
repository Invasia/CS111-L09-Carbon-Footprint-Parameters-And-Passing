// PARTNER NAME: Janelle Yambao
// PARTNER NAME: 
// CS111 SECTION #: 1274
// DATE: May 17, 2025
 
public class Main
{
	public static void main(String[] args)
	{
		//DECLARATION + INITIALIZATION SECTION
		int carEmissions = 0;
		int gasEmissions = 0;
		int natGasEmissions = 0;
		int electricityEmissions = 0;
		int propaneEmissions = 0;
		
		//INPUT SECTION
		// Still no input just yet...
		
		
		//CALCULATION SECTION
		carEmissions = calcVehicleEmissions(25.0, 12000.0);
		natGasEmissions = calcNaturalGasEmissions(50.0, 11.7);
		gasEmissions = calcFuelOilEmissions(30.0, 22.61);
		propaneEmissions = calcPropaneEmissions(25.0, 5.75);
		electricityEmissions = calcElectricityEmissions(400.0, 0.92);

    
		//OUTPUT SECTION
		System.out.println("Vehicle Emissions: " + carEmissions + " lbs CO2/year");
		System.out.println("Natural Gas Emissions: " + natGasEmissions + " lbs CO2/year");
		System.out.println("Fuel Oil Emissions: " + gasEmissions + " lbs CO2/year");
		System.out.println("Propane Emissions: " + propaneEmissions + " lbs CO2/year");
		System.out.println("Electricity Emissions: " + electricityEmissions + " lbs CO2/year");
		
	}
	/* your methods here */
	
	/**
	 * DESCRIPTION: Calculates annual vehicle emissions in pounds of CO2
	 * PRECONDITIONS: Valid doubles are passed in as parameters
	 * POSTCONDITIONS: Returns annual emissions as an int
	 * 
	 * ALGORITHM: (1 / average_mpg) * average_miles_driven * pounds_co2_per_gallon * nonCO2_vehicle_emissions_ratio
	 * 
	 * @param mpg The average miles per gallon of the vehicle
	 * @param avgMilesDriven The average number of miles driven per year
	 * @return Annual vehicle CO2 emissions in whole pounds as an int
	 */
	public static int calcVehicleEmissions(double mpg, double avgMilesDriven)
	{
		double result = Math.round((1 / mpg) * avgMilesDriven * 19.6 * 1.0136847744);

		return (int) result;
	}

	/**
	 * DESCRIPTION: Calculates annual natural gas emissions in pounds of CO2
	 * PRECONDITIONS: Valid doubles are passed in as parameters
	 * POSTCONDITIONS: Returns annual emissions as an int
	 * 
	 * ALGORITHM: monthly_NG_consumption * 12 * EF_natural_gas / 1000
	 * 
	 * @param natGasConsumption Monthly natural gas usage in therms
	 * @param natGasEF Emission factor for natural gas in lbs CO2 per therm
	 * @return Annual natural gas CO2 emissions in whole pounds as an int
	 */
	public static int calcNaturalGasEmissions(double natGasConsumption, double natGasEF)
	{
		double result = Math.round(natGasConsumption * 12 * (natGasEF / 1000));

		return (int) result;
	}

	/**
	 * DESCRIPTION: Calculates annual fuel oil emissions in pounds of CO2
	 * PRECONDITIONS: Valid doubles are passed in as parameters
	 * POSTCONDITIONS: Returns annual emissions as an int
	 * 
	 * ALGORITHM: monthly_fuel_oil_consumption * 12 * emission_factor_fuel_oil_per_gallon
	 * 
	 * @param fuelOilConsumption Monthly fuel oil usage in gallons
	 * @param emissionFactorPerGallon Emission factor in lbs CO2 per gallon of fuel oil
	 * @return Annual fuel oil CO2 emissions in whole pounds as an int
	 */
	public static int calcFuelOilEmissions(double fuelOilConsumption, double emissionFactorPerGallon)
	{
		double result = Math.round(fuelOilConsumption * 12 * emissionFactorPerGallon);
		
		return (int) result;
	}

	/**
	 * DESCRIPTION: Calculates annual propane emissions in pounds of CO2
	 * PRECONDITIONS: Valid doubles are passed in as parameters
	 * POSTCONDITIONS: Returns annual emissions as an int
	 * 
	 * ALGORITHM: monthly_propane_consumption * 12 * EF_propane
	 * 
	 * @param monthlyPropaneConsumption Monthly propane usage in gallons
	 * @param propaneEF Emission factor in lbs CO2 per gallon of propane
	 * @return Annual propane CO2 emissions in whole pounds as an int
	 */
	public static int calcPropaneEmissions(double monthlyPropaneConsumption, double propaneEF)
	{
		double result = Math.round(monthlyPropaneConsumption * 12 * propaneEF);
		
		return (int) result;
	}

	/**
	 * DESCRIPTION: Calculates annual electricity emissions in pounds of CO2
	 * PRECONDITIONS: Valid doubles are passed in as parameters
	 * POSTCONDITIONS: Returns annual emissions as an int
	 * 
	 * ALGORITHM: monthly_elec_consumption * 12 * EMISSION_FACTORS ! C33 / 1000
	 * 
	 * @param monthlyElectricityConsumption Monthly electricity usage in kilowatt-hours (kWh)
	 * @param electricityEF Emission factor in lbs CO2 per kWh
	 * @return Annual electricity CO2 emissions in whole pounds as an int
	 */
	public static int calcElectricityEmissions(double monthlyElectricityConsumption, double electricityEF)
	{
		double result = Math.round(monthlyElectricityConsumption * 12 * (electricityEF / 1000));
		
		return (int) result;
	}

}