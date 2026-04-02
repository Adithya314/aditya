import java.util.ArrayList;
import java.util.Scanner;

class Contact {
    String name;
    String phone;

    Contact(String name, String phone) {
        this.name = name;
        this.phone = phone;
    }
}

public class PhoneBook {
    static ArrayList<Contact> contacts = new ArrayList<>();

    public static void addContact(Scanner sc) {
        System.out.print("Enter Name: ");
        String name = sc.nextLine();

        System.out.print("Enter Phone Number: ");
        String phone = sc.nextLine();

        contacts.add(new Contact(name, phone));
        System.out.println("Contact Added Successfully!");
    }

    public static void viewContacts() {
        if (contacts.isEmpty()) {
            System.out.println("No contacts available.");
            return;
        }

        System.out.println("\nContact List:");
        for (int i = 0; i < contacts.size(); i++) {
            System.out.println((i + 1) + ". " + contacts.get(i).name + " - " + contacts.get(i).phone);
        }
    }

    public static void searchContact(Scanner sc) {
        System.out.print("Enter Name to Search: ");
        String name = sc.nextLine();

        for (Contact c : contacts) {
            if (c.name.equalsIgnoreCase(name)) {
                System.out.println("Found: " + c.name + " - " + c.phone);
                return;
            }
        }

        System.out.println("Contact not found.");
    }

    public static void deleteContact(Scanner sc) {
        System.out.print("Enter Name to Delete: ");
        String name = sc.nextLine();

        for (Contact c : contacts) {
            if (c.name.equalsIgnoreCase(name)) {
                contacts.remove(c);
                System.out.println("Contact Deleted!");
                return;
            }
        }

        System.out.println("Contact not found.");
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int choice;

        do {
            System.out.println("\n--- PhoneBook Menu ---");
            System.out.println("1. Add Contact");
            System.out.println("2. View Contacts");
            System.out.println("3. Search Contact");
            System.out.println("4. Delete Contact");
            System.out.println("5. Exit");

            System.out.print("Enter choice: ");
            choice = Integer.parseInt(sc.nextLine());

            switch (choice) {
                case 1:
                    addContact(sc);
                    break;
                case 2:
                    viewContacts();
                    break;
                case 3:
                    searchContact(sc);
                    break;
                case 4:
                    deleteContact(sc);
                    break;
                case 5:
                    System.out.println("Exiting...");
                    break;
                default:
                    System.out.println("Invalid choice!");
            }
        } while (choice != 5);

        sc.close();
    }
}


Explanation: 

PhoneBook Management System – Code Explanation
 1. Overview
This program is a simple PhoneBook application developed using Java.
It allows users to:

Add a contact

View all contacts

Search for a contact

Delete a contact

The program uses ArrayList to store contact details dynamically.

 2. Class: Contact
Java

class Contact {
    String name;
    String phone;

    Contact(String name, String phone) {
        this.name = name;
        this.phone = phone;
    }
}
 Explanation:
This class represents a single contact.

It contains:

name → stores the contact name

phone → stores the phone number

The constructor initializes these values when a new contact is created.

3. ArrayList Declaration
Java

static ArrayList<Contact> contacts = new ArrayList<>();

 Explanation:
ArrayList is used to store multiple contacts.

It is dynamic (size can grow or shrink).

Each element is an object of the Contact class.

4. Method: addContact()
Java

public static void addContact(Scanner sc)
  
 Function:
Takes user input for:

Name

Phone number

Creates a new Contact object.

Adds it to the contacts list.
  

 Output:

Contact Added Successfully!
 5. Method: viewContacts()
Java

public static void viewContacts()
 Function:
Displays all saved contacts.

Uses a loop to print each contact.

 Logic:
If list is empty → prints:


No contacts available.
Otherwise:


1. Name - Phone
 6. Method: searchContact()
Java

public static void searchContact(Scanner sc)
 Function:
Searches for a contact by name.

✔ Logic:
Uses equalsIgnoreCase() to ignore case differences.

If found:


Found: Name - Phone
If not found:


Contact not found.
 7. Method: deleteContact()
Java

public static void deleteContact(Scanner sc)
 Function:
Deletes a contact based on name.

 Logic:
Loops through contacts.

If match found → removes contact using:

Java

contacts.remove(c);
Prints:


Contact Deleted!
 8. Main Method
Java

public static void main(String[] args)
 Function:
Controls the entire program using a menu-driven approach.

 Menu Options:

1. Add Contact
2. View Contacts
3. Search Contact
4. Delete Contact
5. Exit
Logic:
Uses do-while loop → repeats until user chooses Exit.

Uses switch-case to call appropriate methods.
  

 9. Key Concepts Used
 1. ArrayList
Dynamic data structure

Stores objects (contacts)

 2. Object-Oriented Programming (OOP)
Class (Contact)

Object creation

 3. Scanner
Used for user input

 4. Looping
for loop for traversal

do-while for menu repetition

 5. Conditional Statements
if-else and switch-case
  

 10. Advantages of the Program
Simple and user-friendly

Dynamic memory usage (ArrayList)

Easy to extend (can add update, sorting, etc.)
                

 11. Limitations
Data is not saved permanently (lost after program ends)

No validation for phone number

Cannot handle duplicate names properly
  

🔹 12. Conclusion
This PhoneBook program demonstrates the use of Java collections, object-oriented programming, and user interaction. It is a basic but effective example of how real-world applications like contact management systems work.
