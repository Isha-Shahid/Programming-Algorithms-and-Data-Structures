package EntertainmentDatabaseSystem;

//Initiating  a class named CityBreak that is extended from the main class named EntertainmentDatabaseSystem
	public class CityBreak extends EntertainmentDatabaseSystem {
	    // Following are the attributes initiated that we are going to use 
		 protected String city;
	     protected String Country;
	     protected double duration;

// Initiating a class named CityBreak with its attributes stated above
	public CityBreak(String title,int ID,double price, String city, String Country, double duration){
	     //Following are the attributes from the super class we made named EntertainmentDatabaseSystem 
		 super (title, ID, price);
	     this.city = city;
	     this.Country = Country;
	     this.duration = duration;}
	     
	// Using getters(Accessor to get the value of city)
	public String getcity() 
	{return city;}

	// Using getters(Accessor to get the value of Country)
	public String getCountry() 
	{return Country;}

	// Using getters(Accessor to get the value of duration)
	public double getduration() 
	{return duration;}

	// Using setters(Mutators to set the changes in the value of city)
	public void setcity(String city) 
	{this.city = city;}
	
	// Using setters(Mutators to set the changes in the value of Country)
	public void setCountry(String country) 
	{this.Country = country;}
	
	// Using setters(Mutators to set the changes in the value of duration)
	public void setduration(double duration) 
	{this.duration = duration;}

	//using override method so we can test or use the method defined in its main class in this class
	@Override
	public String toString() {
	    return "ID" + ", \"" +title + "\", £" + price + ", " + city + ", " + Country + ", " + duration;
	    }
	}

