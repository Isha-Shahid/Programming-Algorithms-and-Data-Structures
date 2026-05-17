package EntertainmentDatabaseSystem;

//Implementing Binary Tree as data structure
class BinaryTreeNode {
    Object data; // used to store value
    BinaryTreeNode left; // this denoting the left child of the node
    BinaryTreeNode right;// this denoting the right child of the node

    public BinaryTreeNode(Object data) {
        this.data = data;//Assigns the given data to the data field of the current node.
        this.left = null;//Sets the left child to null/empty by default, that shows the node initially has no left child.
        this.right = null;//Sets the left child to null/empty by default, that shows the node initially has no right6+++++ child.
    }
}
// Defining a class that has root as its attribute.
class BinaryTree {
    private BinaryTreeNode root;

    // This is a method to Add a new entry to the binary tree
    public boolean add(Object entry) {
        if (root == null) {
            root = new BinaryTreeNode(entry);
            return true;
        }
        return addRecursive(root, entry);// Using this to ensure the addition of an entry to its correct position
    }

 // Checking if the any entry already exists or is there any duplicate entry
    private boolean addRecursive(BinaryTreeNode node, Object entry) {
        if (entry.equals(node.data)) {   // checking if entry matches with already existing entry         
            return false; // if entry matches with already existing entry then return false
        }
        if (entry.hashCode() < node.data.hashCode()) {    // Comparing entry with node.data 
            if (node.left == null) {   // here is the condition if left side node is empty then insert a new entry
                node.left = new BinaryTreeNode(entry);
                return true;
            } else {   //  if the left side is not empty then it will again shift to another left to check if its empty
                return addRecursive(node.left, entry);
            }
        } else {
            if (node.right == null) { // here is the condition if the right side node is empty then it can insert another entry
                node.right = new BinaryTreeNode(entry);
                return true;
            } else { //  if the right side is not empty then it will again shift to another right to check if its empty
                return addRecursive(node.right, entry);
            }
        }
    }

    // This is a method to remove an entry from the binary tree
    public boolean remove(Object entry) {
        root = removeRecursive(root, entry); // removeRecursive is known as a helper method and is used here to help in removal of entry
        return root != null; // if there is any value in root then its not equal to null and return true
    }

    private BinaryTreeNode removeRecursive(BinaryTreeNode node, Object entry) {
        if (node == null) { // checking if node is empty
            return null; // return null if there is no value in node
        }

        // Here we are comparing entry and node.data and checking if entry is less then the current node
        if (entry.hashCode() < node.data.hashCode()) { // if the entry is less then node.data then it means it belongs to left side
            node.left = removeRecursive(node.left, entry); 
        } else if (entry.hashCode() > node.data.hashCode()) { // if the entry is greater then the current node
            node.right = removeRecursive(node.right, entry); //if the entry is greater then node.data then it means it belongs to right side
        } else {
            // If the node to be deleted found
            if (node.left == null) { // if null then there is no value in left side or left node
                return node.right; // shifted to right in order to check if it is also null or not
            } else if (node.right == null) { // if right side is also null
                return node.left; // again return to left
            }
            node.data = findMin(node.right);
            node.right = removeRecursive(node.right, node.data);
        }
        return node;
    }

    // Method to find the smallest value 
    private Object findMin(BinaryTreeNode node) {
        Object min = node.data;
        while (node.left != null) {
            min = node.left.data;
            node = node.left;
        }
        return min;
    }

    // Method to print the binary tree entries (in-order traversal)
    public void printTree() {
        printInOrder(root);
    }

    private void printInOrder(BinaryTreeNode node) {
        if (node != null) {
            printInOrder(node.left);
            System.out.println(node.data);
            printInOrder(node.right);
        }
    }

    // Checking if an entry already exists in the binary tree
    public boolean contains(Object entry) {
        return containsRecursive(root, entry);
    }

    private boolean containsRecursive(BinaryTreeNode node, Object entry) {
        if (node == null) {
            return false;
        }
        if (entry.equals(node.data)) {
            return true;
        }
        return entry.hashCode() < node.data.hashCode()
                ? containsRecursive(node.left, entry)
                : containsRecursive(node.right, entry);
    }
}

public class MainTask3BinaryTree {
    private static BinaryTree entertainmentTree = new BinaryTree();

    // Method to populate Initial entries
    public static void main(String[] args) {
        populateTree();

        // Printing Initial entries 
        System.out.println("Initial Entries:");
        entertainmentTree.printTree();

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
        System.out.println("\nRemoveing an entry that is doesn't exists in list:");
        removeEntry(newCityBreak);

        // Now printing the final list after all additions and removals
        System.out.println("\nPrinting Final List of Entries:");
        entertainmentTree.printTree();

        testAddEntry();
        testRemoveEntry();
    }

    /*
     * This process adds a total of 28 entries, each type of entertainment class consists of 7 entries in the list, which helps 
     * populate the system with data for testing
     */
    private static void populateTree() {
        for (int i = 0; i < 7; i++) {
            entertainmentTree.add(new CityBreak("CityBreak Number " + i, 1000 + i, 800 + i, "City" + i, "Country" + i, i));
            entertainmentTree.add(new LocalExcursion("Adventure #" + i, 2000 + i, 1800 + i, "Location" + i, "City" + i, i));
            entertainmentTree.add(new TimeWithCelebrity("Shark Tank " + i, 3000 + i, 2500 + i, "Celebrity" + i, "Event" + i, i % 2 == 0));
            entertainmentTree.add(new Concert("Jamming Session #" + i, 4000 + i, 3500 + i, "Music" + i, "Venue" + i, "Contact" + i));
        }
    }

    // Now we asks the program to print all of the entries in the list
    private static void addEntry(Object entry) {
        if (entertainmentTree.add(entry)) {
            System.out.println("Entry added: " + entry);
        } else {
            System.out.println("Entry already exists: " + entry);
        }
    }

    // Adding an entry and checking if there any duplication of entry
    private static void removeEntry(Object entry) {
        if (entertainmentTree.remove(entry)) {
            System.out.println("Entry removed: " + entry);
        } else {
            System.out.println("Entry not found: " + entry);
        }
    }

    //Removing an entry and checking if the list stays in order
    public static void testAddEntry() {
        BinaryTree testTree = new BinaryTree();
        CityBreak entry = new CityBreak("Test CityBreak", 1200, 1100, "TestCity", "TestCountry", 5);

        if (testTree.add(entry)) {
            System.out.println("testAddEntry: Adding  a new entry - Passed");
        } else {
            System.out.println("testAddEntry: Adding  a new entry - Failed");
        }

        if (!testTree.add(entry)) {
            System.out.println("testAddEntry: Adding an entry that already exists - Passed");
        } else {
            System.out.println("testAddEntry: Adding an entry that already exists- Failed");
        }
    }

    // Testing if the entry removes correctly 
    public static void testRemoveEntry() {
        BinaryTree testTree = new BinaryTree();
        CityBreak entry = new CityBreak("Test CityBreak", 1200, 1100, "TestCity", "TestCountry", 5);

        // Testing the Removal of already existing entry
        testTree.add(entry);
        if (testTree.remove(entry)) {
            System.out.println("testRemoveEntry: Removal of entry that already exists - Passed");
        } else {
            System.out.println("testRemoveEntry: Removal of entry that already exists- Failed");
        }

        // Testing the Removal of the entry that doesn't exists
        if (!testTree.remove(entry)) {
            System.out.println("testRemoveEntry: Removal of entry that doesn't exists- Passed");
        } else {
            System.out.println("testRemoveEntry: Removal of entry that doesn't exists- Failed");
        }
    }
}


