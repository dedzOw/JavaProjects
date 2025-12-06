//Jonny Shank

public class Coffee {
	private String name;
	private int caffeine;
	
	public Coffee() {
		this.name = "none";
		this.caffeine = 50;
	}
	
	public Coffee(String xName, int xCaffeine) {
		this.setCaffeine(xCaffeine);
		this.setName(xName);
	}
	
	//Accessors
	public String getName() {
		return this.name;
	}
	
	public int getCaffeine() {
		return this.caffeine;
	}
	
	//Mutators to check for valid values
	
	public void setName(String xName) {
		this.name = xName;
	}
	
	public void setCaffeine(int xCaffeine) {
		if(xCaffeine<=300 && xCaffeine>=50) {
			this.caffeine = xCaffeine;
		} else {
			System.out.println("Invalid values.");
		}
	}
	
	//Calculates the risky amount and returns it
	public double RiskyAmount() {
		double temp = caffeine/100.0 * 6;
		double cupsAmount = 180 / temp;
		return cupsAmount;
	}

}
