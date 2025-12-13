import java.util.*;

// Contact POJO
class Contact {
    private String firstName;
    private String lastName;
    private String address;
    private String city;
    private String state;
    private String zip;
    private String phone;
    private String email;

    public Contact(String firstName, String lastName, String address,
                   String city, String state, String zip,
                   String phone, String email) {
        this.firstName = firstName;
        this.lastName = lastName;
        this.address = address;
        this.city = city;
        this.state = state;
        this.zip = zip;
        this.phone = phone;
        this.email = email;
    }

    public String getFirstName() { return firstName; }
    public String getCity() { return city; }
    public String getState() { return state; }

    public void setAddress(String address) { this.address = address; }
    public void setCity(String city) { this.city = city; }
    public void setState(String state) { this.state = state; }
    public void setZip(String zip) { this.zip = zip; }
    public void setPhone(String phone) { this.phone = phone; }
    public void setEmail(String email) { this.email = email; }

    @Override
    public String toString() {
        return firstName + " " + lastName + ", " + address + ", " + city + ", " +
                state + " - " + zip + ", Phone: " + phone + ", Email: " + email;
    }
}

// AddressBook class using Collections
class AddressBook {
    private List<Contact> contacts = new ArrayList<>();

    // Add Contact (no duplicate first name)
    public boolean addContact(Contact contact) {
        for (Contact c : contacts) {
            if (c.getFirstName().equalsIgnoreCase(contact.getFirstName())) {
                return false;
            }
        }
        contacts.add(contact);
        return true;
    }

    // Edit Contact by first name
    public boolean editContact(String firstName, Scanner sc) {
        for (Contact c : contacts) {
            if (c.getFirstName().equalsIgnoreCase(firstName)) {
                System.out.print("New Address: "); c.setAddress(sc.nextLine());
                System.out.print("New City: "); c.setCity(sc.nextLine());
                System.out.print("New State: "); c.setState(sc.nextLine());
                System.out.print("New Zip: "); c.setZip(sc.nextLine());
                System.out.print("New Phone: "); c.setPhone(sc.nextLine());
                System.out.print("New Email: "); c.setEmail(sc.nextLine());
                return true;
            }
        }
        return false;
    }

    // Delete Contact
    public boolean deleteContact(String firstName) {
        Iterator<Contact> it = contacts.iterator();
        while (it.hasNext()) {
            if (it.next().getFirstName().equalsIgnoreCase(firstName)) {
                it.remove();
                return true;
            }
        }
        return false;
    }

    // Search by City
    public List<Contact> searchByCity(String city) {
        List<Contact> result = new ArrayList<>();
        for (Contact c : contacts) {
            if (c.getCity().equalsIgnoreCase(city)) result.add(c);
        }
        return result;
    }

    // Search by State
    public List<Contact> searchByState(String state) {
        List<Contact> result = new ArrayList<>();
        for (Contact c : contacts) {
            if (c.getState().equalsIgnoreCase(state)) result.add(c);
        }
        return result;
    }

    // Sort by First Name
    public void sortByName() {
        contacts.sort(Comparator.comparing(Contact::getFirstName));
    }

    // Display All
    public void display() {
        contacts.forEach(System.out::println);
    }
}

// Main AddressBookSystem (Multiple Address Books using Map)
public class AddressBookSystem {
    private static Map<String, AddressBook> books = new HashMap<>();

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Welcome to Address Book System using Collections");

        while (true) {
            System.out.println("\n1.Create AddressBook 2.Add Contact 3.Edit Contact 4.Delete Contact");
            System.out.println("5.Display 6.Search City 7.Search State 8.Sort by Name 9.Exit");
            int choice = Integer.parseInt(sc.nextLine());

            switch (choice) {
                case 1:
                    System.out.print("Enter AddressBook Name: ");
                    books.put(sc.nextLine(), new AddressBook());
                    break;
                case 2:
                    AddressBook abAdd = getBook(sc);
                    if (abAdd != null) addContactUI(abAdd, sc);
                    break;
                case 3:
                    AddressBook abEdit = getBook(sc);
                    if (abEdit != null) {
                        System.out.print("First Name to Edit: ");
                        System.out.println(abEdit.editContact(sc.nextLine(), sc) ? "Updated" : "Not Found");
                    }
                    break;
                case 4:
                    AddressBook abDel = getBook(sc);
                    if (abDel != null) {
                        System.out.print("First Name to Delete: ");
                        System.out.println(abDel.deleteContact(sc.nextLine()) ? "Deleted" : "Not Found");
                    }
                    break;
                case 5:
                    AddressBook abDisp = getBook(sc);
                    if (abDisp != null) abDisp.display();
                    break;
                case 6:
                    AddressBook abCity = getBook(sc);
                    if (abCity != null) {
                        System.out.print("City: ");
                        abCity.searchByCity(sc.nextLine()).forEach(System.out::println);
                    }
                    break;
                case 7:
                    AddressBook abState = getBook(sc);
                    if (abState != null) {
                        System.out.print("State: ");
                        abState.searchByState(sc.nextLine()).forEach(System.out::println);
                    }
                    break;
                case 8:
                    AddressBook abSort = getBook(sc);
                    if (abSort != null) { abSort.sortByName(); abSort.display(); }
                    break;
                case 9:
                    System.exit(0);
            }
        }
    }

    private static AddressBook getBook(Scanner sc) {
        System.out.print("Enter AddressBook Name: ");
        return books.get(sc.nextLine());
    }

    private static void addContactUI(AddressBook ab, Scanner sc) {
        System.out.print("First Name: "); String fn = sc.nextLine();
        System.out.print("Last Name: "); String ln = sc.nextLine();
        System.out.print("Address: "); String ad = sc.nextLine();
        System.out.print("City: "); String city = sc.nextLine();
        System.out.print("State: "); String state = sc.nextLine();
        System.out.print("Zip: "); String zip = sc.nextLine();
        System.out.print("Phone: "); String phone = sc.nextLine();
        System.out.print("Email: "); String email = sc.nextLine();

        boolean added = ab.addContact(new Contact(fn, ln, ad, city, state, zip, phone, email));
        System.out.println(added ? "Contact Added" : "Duplicate First Name");
    }
}
