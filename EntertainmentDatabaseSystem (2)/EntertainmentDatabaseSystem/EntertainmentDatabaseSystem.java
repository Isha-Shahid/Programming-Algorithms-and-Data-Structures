package EntertainmentDatabaseSystem;

//Initiating  a abstract class named EntertainmentDatabaseSystem
	abstract class EntertainmentDatabaseSystem { // A type off prototype that explains such attributes are used in its super classes.
		// Following are the attributes initiated that we are going to use 
	    protected String title;
	    protected int ID;
	    protected double price;

	    // Initiating a class named EntertainmentDatabaseSystem with its attributes stated above
	    public EntertainmentDatabaseSystem (String title,int ID,double price){
	        this.title = title;
	        this.ID = ID;
	        this.price = price;
	        }

	// Using getters(Accessor to get the value of title)
	public String gettitle()
	{return title;}

	// Using getters(Accessor to get the value of ID)
	public int getID()
	{return ID;}

	// Using getters(Accessor to get the value of price)
	public double getprice()
	{return price;}

	// Using setters(Mutators to set the changes in the value of title)
	public void SetTitle(String title )
	{this.title = title;}
	
	// Using setters(Mutators to set the changes in the value of ID)
	public void SetID(int ID)
	{this.ID = ID;}

	// Using setters(Mutators to set the changes in the value of price)
	public void Setprice(double price)
	{this.price = price;}

	//This method overrides the toString() method from the Object class which is the main class of all the classes
	public abstract String toString();

	}

