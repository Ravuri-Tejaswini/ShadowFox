import java.util.*;
class Contact {
    String name;
    String phone;
    String email;

    Contact(String name, String phone, String email) {
        this.name = name;
        this.phone = phone;
        this.email = email;
    }
}


public class ContactManager {

    static ArrayList<Contact> contacts = new ArrayList<>();
    static Scanner sc = new Scanner(System.in);

    public static void main(String[] args) {

        while (true) {
            System.out.println("\n--- Contact Manager ---");
            System.out.println("1. Add Contact");
            System.out.println("2. View Contacts");
            System.out.println("3. Update Contact");
            System.out.println("4. Delete Contact");
            System.out.println("5. Exit");

            System.out.print("Enter choice: ");
            int choice = sc.nextInt();
            sc.nextLine(); // clear buffer

            switch (choice) {
                case 1: addContact(); break;
                case 2: viewContacts(); break;
                case 3: updateContact(); break;
                case 4: deleteContact(); break;
                case 5: return;
                default: System.out.println("Invalid choice!");
            }
        }
    }

    static void addContact() {
        System.out.print("Name: ");
        String name = sc.nextLine();
        System.out.print("Phone: ");
        String phone = sc.nextLine();
        System.out.print("Email: ");
        String email = sc.nextLine();

        contacts.add(new Contact(name, phone, email));
        System.out.println("Contact added!");
    }

    static void viewContacts() {
        if (contacts.isEmpty()) {
            System.out.println("No contacts found!");
            return;
        }

        for (int i = 0; i < contacts.size(); i++) {
            Contact c = contacts.get(i);
            System.out.println(i + ": " + c.name + " | " + c.phone + " | " + c.email);
        }
    }

    static void updateContact() {
        viewContacts();
        System.out.print("Enter index to update: ");
        int index = sc.nextInt();
        sc.nextLine();

        if (index >= 0 && index < contacts.size()) {
            System.out.print("New Name: ");
            contacts.get(index).name = sc.nextLine();
            System.out.print("New Phone: ");
            contacts.get(index).phone = sc.nextLine();
            System.out.print("New Email: ");
            contacts.get(index).email = sc.nextLine();

            System.out.println("Updated!");
        } else {
            System.out.println("Invalid index!");
        }
    }

    static void deleteContact() {
        viewContacts();
        System.out.print("Enter index to delete: ");
        int index = sc.nextInt();

        if (index >= 0 && index < contacts.size()) {
            contacts.remove(index);
            System.out.println("Deleted!");
        } else {
            System.out.println("Invalid index!");
        }
    }
}