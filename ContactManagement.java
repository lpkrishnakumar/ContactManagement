import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Scanner;
import java.util.TreeMap;

public class ContactManagement {

    // HashMap - Name -> Phone Number
    static HashMap<String, String> contacts
        = new HashMap<>();

    // HashMap - Name -> Email
    static HashMap<String, String> emails
        = new HashMap<>();

    // HashMap - Name -> City
    static HashMap<String, String> cities
        = new HashMap<>();

    // LinkedHashMap - Favorites (insertion order)
    static LinkedHashMap<String, String> favorites
        = new LinkedHashMap<>();

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int choice;

        // Add default contacts
        addDefaultContacts();

        System.out.println("╔══════════════════════════════════╗");
        System.out.println("║    KK Contact Management         ║");
        System.out.println("║           System                 ║");
        System.out.println("╚══════════════════════════════════╝");

        do {
            System.out.println("\n================================");
            System.out.println("         MAIN MENU              ");
            System.out.println("================================");
            System.out.println("1.  View All Contacts");
            System.out.println("2.  Add Contact");
            System.out.println("3.  Search Contact");
            System.out.println("4.  Update Contact");
            System.out.println("5.  Delete Contact");
            System.out.println("6.  Add to Favorites");
            System.out.println("7.  View Favorites");
            System.out.println("8.  View by City");
            System.out.println("9.  View Sorted Contacts");
            System.out.println("10. Contact Count");
            System.out.println("11. Exit");
            System.out.println("================================");
            System.out.print("Enter choice (1-11): ");
            choice = sc.nextInt();

            switch(choice) {
                case 1: viewAllContacts(); break;
                case 2: addContact(sc); break;
                case 3: searchContact(sc); break;
                case 4: updateContact(sc); break;
                case 5: deleteContact(sc); break;
                case 6: addToFavorites(sc); break;
                case 7: viewFavorites(); break;
                case 8: viewByCity(sc); break;
                case 9: viewSortedContacts(); break;
                case 10: contactCount(); break;
                case 11:
                    System.out.println("==========================");
                    System.out.println("  Thank you for using     ");
                    System.out.println("  KK Contact System!      ");
                    System.out.println("==========================");
                    break;
                default:
                    System.out.println("❌ Invalid choice!");
            }
        } while(choice != 11);

        sc.close();
    }

    // ========================
    // Default Contacts
    // ========================
    static void addDefaultContacts() {
        contacts.put("Krishna Kumar", "9876543210");
        contacts.put("Ravi",          "9123456789");
        contacts.put("Priya",         "9988776655");
        contacts.put("Suresh",        "9345678901");
        contacts.put("Meena",         "9456789012");

        emails.put("Krishna Kumar", "krishna@gmail.com");
        emails.put("Ravi",          "ravi@gmail.com");
        emails.put("Priya",         "priya@gmail.com");
        emails.put("Suresh",        "suresh@gmail.com");
        emails.put("Meena",         "meena@gmail.com");

        cities.put("Krishna Kumar", "Cuddalore");
        cities.put("Ravi",          "Chennai");
        cities.put("Priya",         "Chennai");
        cities.put("Suresh",        "Madurai");
        cities.put("Meena",         "Trichy");
    }

    // ========================
    // 1. View All Contacts
    // ========================
    static void viewAllContacts() {
        System.out.println("\n--- All Contacts ---");

        if(contacts.isEmpty()) {
            System.out.println("❌ No contacts found!");
            return;
        }

        System.out.println("Total Contacts: " +
            contacts.size());
        System.out.println();

        int count = 1;
        for(Map.Entry<String, String> entry :
            contacts.entrySet()) {

            String name = entry.getKey();
            String phone = entry.getValue();

            System.out.println("--------------------------------");
            System.out.println("No.    : " + count++);
            System.out.println("Name   : " + name);
            System.out.println("Phone  : " + phone);
            System.out.println("Email  : " +
                emails.getOrDefault(name, "N/A"));
            System.out.println("City   : " +
                cities.getOrDefault(name, "N/A"));
            System.out.println("Fav    : " +
                (favorites.containsKey(name) ?
                "⭐ Yes" : "No"));
        }
        System.out.println("--------------------------------");
    }

    // ========================
    // 2. Add Contact
    // ========================
    static void addContact(Scanner sc) {
        System.out.println("\n--- Add New Contact ---");
        sc.nextLine();

        System.out.print("Enter Name: ");
        String name = sc.nextLine();

        // Check duplicate
        if(contacts.containsKey(name)) {
            System.out.println("❌ Contact already exists!");
            return;
        }

        System.out.print("Enter Phone Number: ");
        String phone = sc.nextLine();

        if(phone.length() != 10) {
            System.out.println("❌ Invalid phone number!" +
                " Must be 10 digits!");
            return;
        }

        System.out.print("Enter Email: ");
        String email = sc.nextLine();

        System.out.print("Enter City: ");
        String city = sc.nextLine();

        // Add to HashMaps
        contacts.put(name, phone);
        emails.put(name, email);
        cities.put(name, city);

        System.out.println("\n✅ Contact Added!");
        System.out.println("--------------------------------");
        System.out.println("Name   : " + name);
        System.out.println("Phone  : " + phone);
        System.out.println("Email  : " + email);
        System.out.println("City   : " + city);
        System.out.println("--------------------------------");
    }

    // ========================
    // 3. Search Contact
    // ========================
    static void searchContact(Scanner sc) {
        System.out.println("\n--- Search Contact ---");
        sc.nextLine();

        System.out.print("Enter Name or Phone: ");
        String keyword = sc.nextLine();

        boolean found = false;

        // Search by name
        if(contacts.containsKey(keyword)) {
            printContact(keyword);
            found = true;
        } else {
            // Search by phone
            for(Map.Entry<String, String> entry :
                contacts.entrySet()) {
                if(entry.getValue().equals(keyword)) {
                    printContact(entry.getKey());
                    found = true;
                    break;
                }
            }

            // Partial name search
            if(!found) {
                for(String name : contacts.keySet()) {
                    if(name.toLowerCase()
                        .contains(keyword.toLowerCase())) {
                        printContact(name);
                        found = true;
                    }
                }
            }
        }

        if(!found) System.out.println(
            "❌ Contact not found!");
    }

    // Print single contact
    static void printContact(String name) {
        System.out.println("\n✅ Contact Found!");
        System.out.println("--------------------------------");
        System.out.println("Name   : " + name);
        System.out.println("Phone  : " +
            contacts.get(name));
        System.out.println("Email  : " +
            emails.getOrDefault(name, "N/A"));
        System.out.println("City   : " +
            cities.getOrDefault(name, "N/A"));
        System.out.println("Fav    : " +
            (favorites.containsKey(name) ?
            "⭐ Yes" : "No"));
        System.out.println("--------------------------------");
    }

    // ========================
    // 4. Update Contact
    // ========================
    static void updateContact(Scanner sc) {
        System.out.println("\n--- Update Contact ---");
        sc.nextLine();

        System.out.print("Enter Name to update: ");
        String name = sc.nextLine();

        if(!contacts.containsKey(name)) {
            System.out.println("❌ Contact not found!");
            return;
        }

        System.out.println("Current Details:");
        printContact(name);

        System.out.println("\nWhat to update?");
        System.out.println("1. Phone Number");
        System.out.println("2. Email");
        System.out.println("3. City");
        System.out.println("4. All");
        System.out.print("Enter choice: ");
        int choice = sc.nextInt();
        sc.nextLine();

        switch(choice) {
            case 1:
                System.out.print("New Phone: ");
                contacts.put(name, sc.nextLine());
                break;
            case 2:
                System.out.print("New Email: ");
                emails.put(name, sc.nextLine());
                break;
            case 3:
                System.out.print("New City: ");
                cities.put(name, sc.nextLine());
                break;
            case 4:
                System.out.print("New Phone: ");
                contacts.put(name, sc.nextLine());
                System.out.print("New Email: ");
                emails.put(name, sc.nextLine());
                System.out.print("New City: ");
                cities.put(name, sc.nextLine());
                break;
            default:
                System.out.println("❌ Invalid choice!");
                return;
        }

        System.out.println("✅ Contact Updated!");
        printContact(name);
    }

    // ========================
    // 5. Delete Contact
    // ========================
    static void deleteContact(Scanner sc) {
        System.out.println("\n--- Delete Contact ---");
        sc.nextLine();

        System.out.print("Enter Name to delete: ");
        String name = sc.nextLine();

        if(!contacts.containsKey(name)) {
            System.out.println("❌ Contact not found!");
            return;
        }

        System.out.println("Delete: " + name +
            "? (yes/no)");
        String confirm = sc.nextLine();

        if(confirm.equalsIgnoreCase("yes")) {
            contacts.remove(name);
            emails.remove(name);
            cities.remove(name);
            favorites.remove(name);
            System.out.println("✅ Contact Deleted!");
        } else {
            System.out.println("❌ Delete cancelled!");
        }
    }

    // ========================
    // 6. Add to Favorites
    // ========================
    static void addToFavorites(Scanner sc) {
        System.out.println("\n--- Add to Favorites ---");
        sc.nextLine();

        System.out.print("Enter Name: ");
        String name = sc.nextLine();

        if(!contacts.containsKey(name)) {
            System.out.println("❌ Contact not found!");
            return;
        }

        if(favorites.containsKey(name)) {
            System.out.println("⭐ Already in favorites!");
            return;
        }

        favorites.put(name, contacts.get(name));
        System.out.println("✅ Added to Favorites!");
        System.out.println("Name  : " + name);
        System.out.println("Phone : " +
            contacts.get(name));
    }

    // ========================
    // 7. View Favorites
    // ========================
    static void viewFavorites() {
        System.out.println("\n--- Favorite Contacts ---");

        if(favorites.isEmpty()) {
            System.out.println("❌ No favorites yet!");
            return;
        }

        System.out.println("Total Favorites: " +
            favorites.size());
        System.out.println();

        int count = 1;
        for(Map.Entry<String, String> entry :
            favorites.entrySet()) {
            System.out.println("⭐ " + count++ +
                ". " + entry.getKey() +
                " → " + entry.getValue());
        }
    }

    // ========================
    // 8. View by City
    // ========================
    static void viewByCity(Scanner sc) {
        System.out.println("\n--- View by City ---");
        sc.nextLine();

        System.out.print("Enter City name: ");
        String city = sc.nextLine();

        boolean found = false;
        int count = 1;

        System.out.println("\nContacts in " + city + ":");
        System.out.println("--------------------------------");

        for(Map.Entry<String, String> entry :
            cities.entrySet()) {
            if(entry.getValue()
                .equalsIgnoreCase(city)) {
                String name = entry.getKey();
                System.out.println(count++ +
                    ". " + name +
                    " → " + contacts.get(name));
                found = true;
            }
        }

        if(!found) System.out.println(
            "❌ No contacts in " + city + "!");
        else System.out.println("--------------------------------");
    }

    // ========================
    // 9. View Sorted Contacts
    // ========================
    static void viewSortedContacts() {
        System.out.println("\n--- Sorted Contacts ---");
        System.out.println("(Sorted A to Z)");
        System.out.println();

        // TreeMap auto sorts by key
        TreeMap<String, String> sorted =
            new TreeMap<>(contacts);

        int count = 1;
        for(Map.Entry<String, String> entry :
            sorted.entrySet()) {
            System.out.println(count++ + ". " +
                entry.getKey() +
                " → " + entry.getValue());
        }
    }

    // ========================
    // 10. Contact Count
    // ========================
    static void contactCount() {
        System.out.println("\n--- Contact Count ---");
        System.out.println("================================");
        System.out.println("Total Contacts  : " +
            contacts.size());
        System.out.println("Total Favorites : " +
            favorites.size());

        // Count by city using HashMap
        HashMap<String, Integer> cityCount =
            new HashMap<>();

        for(String city : cities.values()) {
            cityCount.put(city,
                cityCount.getOrDefault(city, 0) + 1);
        }

        System.out.println("\n📍 Contacts by City:");
        System.out.println("--------------------------------");
        for(Map.Entry<String, Integer> entry :
            cityCount.entrySet()) {
            System.out.println(entry.getKey() +
                " : " + entry.getValue() +
                " contacts");
        }

        // Count by first letter
        HashMap<Character, Integer> letterCount =
            new HashMap<>();

        for(String name : contacts.keySet()) {
            char letter = name.charAt(0);
            letterCount.put(letter,
                letterCount.getOrDefault(
                letter, 0) + 1);
        }

        System.out.println("\n🔤 Contacts by Letter:");
        System.out.println("--------------------------------");
        TreeMap<Character, Integer> sortedLetters =
            new TreeMap<>(letterCount);
        for(Map.Entry<Character, Integer> entry :
            sortedLetters.entrySet()) {
            System.out.println(entry.getKey() +
                " : " + entry.getValue() +
                " contacts");
        }
        System.out.println("================================");
    }
}