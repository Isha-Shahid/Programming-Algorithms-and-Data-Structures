package EntertainmentDatabaseSystem;

//Initiating  a class named LocalExcursion that is extended from the main class named EntertainmentDatabaseSystem
public class LocalExcursion extends EntertainmentDatabaseSystem {
    protected String typeOfActivity; 
    protected String location;
    protected double duration;

  //Initiating a class named LocalExcursion with its attributes stated above
    public LocalExcursion(String title, int ID, double price, String typeOfActivity, String location, double duration) {
        super(title, ID, price);
        this.typeOfActivity = typeOfActivity;
        this.location = location;
        this.duration = duration;
    }

	// Using getters(Accessor to get the value of typeOfActivity)
    public String getTypeOfActivity() {
        return typeOfActivity;
    }

	// Using getters(Accessor to get the value of location)
    public String getLocation() {
        return location;
    }

	// Using getters(Accessor to get the value of duration)
    public double getDuration() {
        return duration;
    }

	// Using setters(Mutators to set the changes in the value of typeOfActivity)
    public void setTypeOfActivity(String typeOfActivity) {
        this.typeOfActivity = typeOfActivity;
    }

	// Using setters(Mutators to set the changes in the value of location)
    public void setLocation(String location) { 
        this.location = location;
    }

	// Using setters(Mutators to set the changes in the value of duration)
    public void setDuration(double duration) {
        this.duration = duration;
    }

	//using override method so we can test or use the method defined in its main class in this class
    @Override
    public String toString() {
    	return ID + ", \"" + title + "\", £" + price + ", " + typeOfActivity + ", " + location + ", " + duration + " hours";
    
    }
}


