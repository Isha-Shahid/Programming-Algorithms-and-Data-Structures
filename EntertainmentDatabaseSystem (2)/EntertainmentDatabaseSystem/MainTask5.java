package EntertainmentDatabaseSystem;

// We initiated a class to manage its objects with an object that will store the entries and other object named as size that will
//check on the total number of entries in array
class CustomArray {
    private Object[] data;
    private int size;

    // This initialized the array with the size of 10 and the size 0
    public CustomArray() {
        data = new Object[10];
        size = 0;
    }

    // This method is used to add an entries, if there is not space in array then it will resize it
    public void add(Object entries) {
        if (size == data.length) {
            resize();
        }
        data[size++] = entries; // This will add the entries and  and increment the size
    }

    // In this we will be searching for a entry on a particular index
    public Object get(int index) {
        if (index < 0 || index >= size) {
            throw new IndexOutOfBoundsException("Index out of bounds."); // This will throw an error if wrong index is inserted
        }
        return data[index];
    }

    // This stores the entry to a particular index
    public void set(int index, Object entries) {
        if (index < 0 || index >= size) {
            throw new IndexOutOfBoundsException("Index out of bounds."); // This will throw an error if wrong index is inserted
        }
        data[index] = entries;
    }

    // This will count and returns the total number of elements
    public int size() {
        return size;
    }

    // This will return a list of an array from start to stop
    public CustomArray subList(int start, int end) {
        if (start < 0 || end > size || start > end) { 
            throw new IllegalArgumentException("The sublist created is of invalid range."); //This will return invalid range for this sublist
        }
        
        // New array for the sublist
        CustomArray subArray = new CustomArray();
        for (int i = start; i < end; i++) {
            subArray.add(data[i]); // This will add all of the entries to the list
        }
        return subArray; 
    }

    // This will resize the array and will make it the double of the current array
    private void resize() {
        Object[] newData = new Object[data.length * 2];
        System.arraycopy(data, 0, newData, 0, data.length); // This will copy paste all of the entries which were in the old array
        data = newData; // This will now replace the old array with the new one. 
    }
}

public class MainTask5 {
    private static CustomArray entertainmentList = new CustomArray();

    public static void main(String[] args) {
        populateList();

        System.out.println("Initial Entries:");
        printList();

        // Sort the list using merge sort by descending price
        System.out.println("\nSorting entries by descending price:");
        sortEntriesByDescendingPrice(entertainmentList);
        printReport();

        // Unit test for sortEntriesByDescendingPrice
        testSortEntriesByDescendingPrice();
    }

    private static void populateList() {
        for (int i = 0; i < 7; i++) {
            entertainmentList.add(new CityBreak("CityBreak Number " + i, 1000 + i, 800 + i, "City" + i, "Country" + i, i));
            entertainmentList.add(new LocalExcursion("Adventure #" + i, 2000 + i, 1800 + i, "Location" + i, "City" + i, i));
            entertainmentList.add(new TimeWithCelebrity("Shark Tank " + i, 3000 + i, 2500 + i, "Celebrity" + i, "Event" + i, i % 2 == 0));
            entertainmentList.add(new Concert("Jamming Session #" + i, 4000 + i, 3500 + i, "Music" + i, "Location" + i, "Contact" + i));
        }
    }

    private static void printList() {
        for (int i = 0; i < entertainmentList.size(); i++) {
            System.out.println(entertainmentList.get(i));
        }
    }

    public static void sortEntriesByDescendingPrice(CustomArray list) {
        if (list.size() <= 1) {
            return;
        }

        int mid = list.size() / 2;
        CustomArray left = list.subList(0, mid);
        CustomArray right = list.subList(mid, list.size());

        sortEntriesByDescendingPrice(left);
        sortEntriesByDescendingPrice(right);

        merge(list, left, right);
    }

    private static void merge(CustomArray list, CustomArray left, CustomArray right) {
        int i = 0, j = 0, k = 0;

        while (i < left.size() && j < right.size()) {
            double leftPrice = getPrice(left.get(i));
            double rightPrice = getPrice(right.get(j));

            if (leftPrice >= rightPrice) {
                list.set(k++, left.get(i++));
            } else {
                list.set(k++, right.get(j++));
            }
        }

        while (i < left.size()) {
            list.set(k++, left.get(i++));
        }

        while (j < right.size()) {
            list.set(k++, right.get(j++));
        }
    }

    private static double getPrice(Object entry) {
        if (entry instanceof CityBreak) {
            return ((CityBreak) entry).getprice();
        } else if (entry instanceof LocalExcursion) {
            return ((LocalExcursion) entry).getprice();
        } else if (entry instanceof TimeWithCelebrity) {
            return ((TimeWithCelebrity) entry).getprice();
        } else if (entry instanceof Concert) {
            return ((Concert) entry).getprice();
        }
        return 0;
    }

    public static void printReport() {
        System.out.println("\nReport of Sorted Entries:");
        for (int i = 0; i < entertainmentList.size(); i++) {
            System.out.println(entertainmentList.get(i));
        }
    }

    public static void testSortEntriesByDescendingPrice() {
        System.out.println("\nUnit Test: testSortEntriesByDescendingPrice");

        CustomArray testList = new CustomArray();
        testList.add(new CityBreak("Sample1", 100, 80, "City1", "Country1", 1));
        testList.add(new LocalExcursion("Sample2", 500, 480, "Location1", "City2", 2));
        testList.add(new TimeWithCelebrity("Sample3", 300, 280, "Celebrity1", "Event1", true));
        testList.add(new Concert("Sample4", 200, 180, "Music1", "Location2", "Contact1"));

        sortEntriesByDescendingPrice(testList);

        boolean isSorted = true;
        for (int i = 0; i < testList.size() - 1; i++) {
            double price1 = getPrice(testList.get(i));
            double price2 = getPrice(testList.get(i + 1));
            if (price1 < price2) {
                isSorted = false;
                break;
            }
        }

        if (isSorted) {
            System.out.println("Test passed: List is sorted in descending price order.");
        } else {
            System.out.println("Test failed: List is not sorted correctly.");
        }
    }
}

