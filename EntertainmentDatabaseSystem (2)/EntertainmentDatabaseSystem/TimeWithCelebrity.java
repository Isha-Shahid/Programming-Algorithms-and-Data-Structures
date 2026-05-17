package EntertainmentDatabaseSystem;

//Initiating  a class named TimeWithCelebrity that is extended from the main class named EntertainmentDatabaseSystem
public class TimeWithCelebrity extends EntertainmentDatabaseSystem {
protected String Celebrityname; 
protected String typeofactivity;
protected boolean flag;

//Initiating a class named TimeWithCelebrity with its attributes stated above
    public TimeWithCelebrity(String title, int ID, double price, String Celebrityname, String typeofactivity, boolean flag) {
        super(title, ID, price);
        this.Celebrityname = Celebrityname;
        this.typeofactivity = typeofactivity;
        this.flag = flag;
    }

	// Using getters(Accessor to get the value of Celebrityname)
    public String getCelebrityname() {
        return Celebrityname;
    }

	// Using getters(Accessor to get the value of typeofactivity)
    public String gettypepfacitivty() {
        return typeofactivity;
    }

	// Using getters(Accessor to get the value of flag)
    public boolean getflag() {
        return flag;
    }

	// Using setters(Mutators to set the changes in the value of Celebrityname)
    public void setCelebrityname(String Celebrityname) {
        this.Celebrityname = Celebrityname;
    }

	// Using setters(Mutators to set the changes in the value of typeofactivity)
    public void settypeofactivity(String typeofactivity) { 
        this.typeofactivity = typeofactivity;
    }

	// Using setters(Mutators to set the changes in the value of flag)
    public void setflag(boolean flag) {
        this.flag = flag;
    }

	//using override method so we can test or use the method defined in its main class in this class
    @Override
    public String toString() {
    	return ID + ", \"" + title + "\", £" + price + ", " + Celebrityname + ", " + typeofactivity + ", " + flag;
    }
}


