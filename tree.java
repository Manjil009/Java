
import java.util.Scanner; // 1. Import the Scanner class

public class tree {
    public static void main(String[] argus) {

        // Existing inventory data
        String m1 = "paracetamol"; String m2 = "synax"; String m3 = "strepsils";
        double p1 = 2.5; double p2 = 3.5; double p3 = 4.5;
        int s1 = 150; int s2 = 20; int s3 = 35;
        String pre1 = "yes"; String pre2 = "No"; String pre3 = "No";

        // --- Start of User Input ---
        Scanner scanner = new Scanner(System.in); // 2. Create a Scanner object
        
        // 3. Prompt the user for input
        System.out.print("Enter the medicine name to check: ");
        String medicineName = scanner.nextLine(); // 4. Read user input
        
        scanner.close(); // Close the scanner
        // --- End of User Input ---
        
        // Display the Inventory Report
        System.out.println("----------------------------------------");
        System.out.println("       AUSHADI PASAL INVENTORY REPORT   ");
        System.out.println("----------------------------------------");
        System.out.println("Medicine | Price | Stock | Prescription ");
        System.out.println(m1 + " | " + p1 + " | " + s1 + " | " + pre1);
        System.out.println(m2 + " | " + p2 + " | " + s2 + " | " + pre2);
        System.out.println(m3 + " | " + p3 + " | " + s3 + " | " + pre3);
        System.out.println("----------------------------------------");
        System.out.println("Note:Check expiry before use");
        
        // Now you can use the variable 'medicineName' (which holds the user's input) 
        // to check or search the inventory.
        System.out.println("\n--- Search Result ---");
        if (medicineName.equalsIgnoreCase(m1)) {
            System.out.println("Details for " + medicineName + ": Price " + p1 + ", Stock " + s1);
        } else if (medicineName.equalsIgnoreCase(m2)) {
            System.out.println("Details for " + medicineName + ": Price " + p2 + ", Stock " + s2);
        } else if (medicineName.equalsIgnoreCase(m3)) {
            System.out.println("Details for " + medicineName + ": Price " + p3 + ", Stock " + s3);
        } else {
            System.out.println("Sorry, " + medicineName + " was not found in the initial inventory.");
        }
    }
}