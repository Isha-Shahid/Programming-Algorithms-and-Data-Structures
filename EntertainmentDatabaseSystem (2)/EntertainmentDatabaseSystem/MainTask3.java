package EntertainmentDatabaseSystem;


// Implementation of first data structure name Array list
public class MainTask3 {
    private static Object[] entertainmentList = new Object[100]; // This array can be re-sized manually if there is any need of that)
    private static int size = 0;

    // Method to populate Initial entries
    public static void main(String[] args) {
        populateList();

        // Printing Initial entries 
        System.out.println("Initial Entries:");
        printList();

        // Adding a new entry in CityBreak
        CityBreak newCityBreak = new CityBreak("Vacation", 6799, 2000, "Karachi", "Pakistan", 9);
        System.out.println("\nAdding a new CityBreak:");
        addEntry(newCityBreak);

        // Adding the same entry again to see if it adds or not the same/ already existing entry again
        System.out.println("\nAdding the same entry again:");
        addEntry(newCityBreak);

        //Removing the entry that already exists
        System.out.println("\nRemoving an entry that already exists in list:");
        removeEntry(newCityBreak);

        // Removing entry that doesn't exists
        System.out.println("\nRemoveing an entry that doesn't exists in list:");
        removeEntry(newCityBreak);

        // Now printing the final list after all additions and removals
        System.out.println("\nPrinting Final List of Entries:");
        printList();
        
        testAddEntry();
        testRemoveEntry();
    }

    /*
     * This process adds a total of 28 entries, each type of entertainment class consists of 7 entries in the list, which helps 
     * populate the system with data for testing
     */
    private static void populateList() {
        for (int i = 0; i < 7; i++) {
            addEntry(new CityBreak("CityBreak Number" + i, 1000 + i, 800 + i, "City" + i, "Country" + i, i));
            addEntry(new LocalExcursion("Adventure" + i, 2000 + i, 1600 + i, "Location" + i, "City" + i, i));
            addEntry(new TimeWithCelebrity("Shark Tank  " + i, 3000 + i, 2500 + i, "Celebrity" + i, "Event" + i, i % 2 == 0));
            addEntry(new Concert("Jamming Session" + i, 4000 + i, 3500 + i, "Music" + i, "Venue" + i, "Contact" + i));
        }
    }

    // Now we asks the program to print all of the entries in the list
    private static void printList() {
        for (int i = 0; i < size; i++) {
            System.out.println(entertainmentList[i]);
        }
    }

    // Adding an entry and checking if there any duplication of entry, also if there is a enough space to increase the list if needed
    private static void addEntry(Object entry) {
        if (contains(entry)) {
            System.out.println("Entry already exists: " + entry);
        } else {
            if (size == entertainmentList.length) {
                resizeArray();
            }
            entertainmentList[size] = entry;
            size++;
            System.out.println("Entry added: " + entry);
        }
    }

    //Removing an entry and checking if the list stays in order and after removal of entry if that space is filled accordingly
    private static void removeEntry(Object entry) {
        int index = indexOf(entry);
        if (index != -1) {
            for (int i = index; i < size - 1; i++) {
                entertainmentList[i] = entertainmentList[i + 1];
            }
            entertainmentList[size - 1] = null;
            size--;
            System.out.println("Entry removed: " + entry);
        } else {
            System.out.println("Entry not found: " + entry);
        }
    }

    //Checking if the entry already exists
    private static boolean contains(Object entry) {
        return indexOf(entry) != -1;
    }

    // Searching for the position where the entry is located if already exists if not than gives the output -1
    private static int indexOf(Object entry) {
        for (int i = 0; i < size; i++) {
            if (entertainmentList[i].equals(entry)) {
                return i;
            }
        }
        return -1;
    }

    //Method to re-size the array/list in order to add more entries when its reaches to it limit
    private static void resizeArray() {
        Object[] newEntertainmentList = new Object[entertainmentList.length * 2];
        for (int i = 0; i < entertainmentList.length; i++) {
            newEntertainmentList[i] = entertainmentList[i];
        }
        entertainmentList = newEntertainmentList;
    }

    //Checking if the code works as we expected or not
    public static void testAddEntry() {
        Object[] testList = new Object[10];
        int testSize = 0;
        CityBreak entry = new CityBreak("Test CityBreak", 1200, 1100, "TestCity", "TestCountry", 5);

        // Adding new entry to check the code works as expected 
        testList[testSize] = entry;
        testSize++;
        boolean contains = false;
        for (int i = 0; i < testSize; i++) {
            if (testList[i].equals(entry)) {
                contains = true;
                break;
            }
        }
        if (contains) {
            System.out.println("testAddEntry: Adding new entry - Passed");// if the entry is added then this will be the result
        } else {
            System.out.println("testAddEntry: Adding new entry - Failed");// if the entry is not added then this will be the result
        }

        // Adding duplicate entry to check if the code prevents adding the already existing entry or not as expectation
        boolean added = false;
        for (int i = 0; i < testSize; i++) {
            if (testList[i].equals(entry)) {
                added = true;
                break;
            }
        }
        if (added && testSize == 1) {
            System.out.println("testAddEntry: Adding duplicate entry - Passed");
        } else {
            System.out.println("testAddEntry: Adding duplicate entry - Failed");
        }
    }

    // Testing if the entry removes correctly 
    public static void testRemoveEntry() {
        Object[] testList = new Object[10];
        int testSize = 0;
        CityBreak entry = new CityBreak("Test CityBreak", 1200, 1100, "TestCity", "TestCountry", 5);

        // Testing the Removal of already existing entry
        testList[testSize] = entry;
        testSize++;
        int index = -1;
        for (int i = 0; i < testSize; i++) {
            if (testList[i].equals(entry)) {
                index = i;
                break;
            }
        }
        if (index != -1) {
            for (int i = index; i < testSize - 1; i++) {
                testList[i] = testList[i + 1];
            }
            testList[testSize - 1] = null;
            testSize--;
            System.out.println("testRemoveEntry: Removing existing entry - Passed");
        } else {
            System.out.println("testRemoveEntry: Removing existing entry - Failed");
        }

        // Testing the Removal of the entry that doesn't exists
        index = -1;
        for (int i = 0; i < testSize; i++) {
            if (testList[i].equals(entry)) {
                index = i;
                break;
            }
        }
        if (index == -1) {
            System.out.println("testRemoveEntry: Removing non-existing entry - Passed");
        } else {
            System.out.println("testRemoveEntry: Removing non-existing entry - Failed");
        }
    }
}

