package EntertainmentDatabaseSystem;

//Initiating  a class named Concert that is extended from the main class named EntertainmentDatabaseSystem
public class Concert extends EntertainmentDatabaseSystem {
private String detailsOfTheProgram; 
private String Location;
private String date;

//Initiating a class named Concert with its attributes stated above
    public Concert(String title, int ID, double price, String detailsOfTheProgram, String Location, String date ) {
        super(title, ID, price);
        this.detailsOfTheProgram = detailsOfTheProgram;
        this.Location = Location;
        this.date = date;
    }

	// Using getters(Accessor to get the value of detailsOfTheProgram)
    public String getdetailsOfTheProgram() {
        return detailsOfTheProgram;
    }

	// Using getters(Accessor to get the value of Location)
    public String getLocation() {
        return Location;
    }

	// Using getters(Accessor to get the value of date)
    public String getdate() {
        return date;
    }

	// Using setters(Mutators to set the changes in the value of detailsOfTheProgram)
    public void setdetailsOfTheProgram(String detailsOfTheProgram) {
        this.detailsOfTheProgram = detailsOfTheProgram;
    }

	// Using setters(Mutators to set the changes in the value of Location)
    public void setLocation(String Location) { 
        this.Location = Location;
    }

	// Using setters(Mutators to set the changes in the value of date)
    public void setdate(String date) {
        this.date = date;
    }

	//using override method so we can test or use the method defined in its main class in this class
    @Override
    public String toString() {
    	 return ID + ", \"" + title + "\", £" + price + ", " + detailsOfTheProgram + ", " + Location + ", " + date;
    }



}

