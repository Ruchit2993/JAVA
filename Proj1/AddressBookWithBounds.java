import javax.swing.*;
import java.awt.event.*;
import java.util.ArrayList;

class Contact {
    String name;
    String address;
    String phone;
    String email;

    public Contact(String name, String address, String phone, String email) {
        this.name = name;
        this.address = address;
        this.phone = phone;
        this.email = email;
    }
}

public class AddressBookWithBounds extends JFrame {
    private ArrayList<Contact> contacts = new ArrayList<>();
    private JTextField nameField, addressField, phoneField, emailField, searchField;
    private JTextArea displayArea;

    public AddressBookWithBounds() {
        // Set up frame
        setTitle("Address Book");
        setSize(450, 600);
        setLayout(null);
        setDefaultCloseOperation(EXIT_ON_CLOSE);

        // Add labels and fields
        JLabel nameLabel = new JLabel("Name:");
        nameLabel.setBounds(30, 30, 80, 30);
        add(nameLabel);

        nameField = new JTextField();
        nameField.setBounds(120, 30, 200, 30);
        add(nameField);

        JLabel addressLabel = new JLabel("Address:");
        addressLabel.setBounds(30, 80, 80, 30);
        add(addressLabel);

        addressField = new JTextField();
        addressField.setBounds(120, 80, 200, 30);
        add(addressField);

        JLabel phoneLabel = new JLabel("Phone:");
        phoneLabel.setBounds(30, 130, 80, 30);
        add(phoneLabel);

        phoneField = new JTextField();
        phoneField.setBounds(120, 130, 200, 30);
        add(phoneField);

        JLabel emailLabel = new JLabel("Email:");
        emailLabel.setBounds(30, 180, 80, 30);
        add(emailLabel);

        emailField = new JTextField();
        emailField.setBounds(120, 180, 200, 30);
        add(emailField);

        // Add buttons
        JButton addButton = new JButton("Add");
        addButton.setBounds(30, 230, 80, 30);
        add(addButton);

        JButton updateButton = new JButton("Update");
        updateButton.setBounds(120, 230, 80, 30);
        add(updateButton);

        JButton deleteButton = new JButton("Delete");
        deleteButton.setBounds(210, 230, 80, 30);
        add(deleteButton);

        JButton searchButton = new JButton("Search");
        searchButton.setBounds(300, 230, 80, 30);
        add(searchButton);

        JButton clearButton = new JButton("Clear");
        clearButton.setBounds(30, 280, 80, 30);
        add(clearButton);

        JButton exitButton = new JButton("Exit");
        exitButton.setBounds(120, 280, 80, 30);
        add(exitButton);

        // Add display area
        displayArea = new JTextArea();
        displayArea.setBounds(30, 330, 350, 150);
        displayArea.setEditable(false);
        add(displayArea);

        // Add search field
        JLabel searchLabel = new JLabel("Search Name:");
        searchLabel.setBounds(30, 500, 100, 30);
        add(searchLabel);

        searchField = new JTextField();
        searchField.setBounds(140, 500, 240, 30);
        add(searchField);

        // Add action listeners
        addButton.addActionListener(e -> addContact());
        updateButton.addActionListener(e -> updateContact());
        deleteButton.addActionListener(e -> deleteContact());
        searchButton.addActionListener(e -> searchContact());
        clearButton.addActionListener(e -> clearFields());
        exitButton.addActionListener(e -> System.exit(0));
    }

    private void addContact() {
        String name = nameField.getText();
        String address = addressField.getText();
        String phone = phoneField.getText();
        String email = emailField.getText();

        if (!name.isEmpty() && !phone.isEmpty()) {
            contacts.add(new Contact(name, address, phone, email));
            displayArea.setText("Contact added successfully!\n");
            displayContacts();
            clearFields();
        } else {
            displayArea.setText("Name and Phone are required!");
        }
    }

    private void updateContact() {
        String name = searchField.getText();
        boolean found = false;

        for (Contact contact : contacts) {
            if (contact.name.equalsIgnoreCase(name)) {
                contact.address = addressField.getText();
                contact.phone = phoneField.getText();
                contact.email = emailField.getText();
                displayArea.setText("Contact updated successfully!\n");
                displayContacts();
                clearFields();
                found = true;
                break;
            }
        }

        if (!found) {
            displayArea.setText("Contact not found!");
        }
    }

    private void deleteContact() {
        String name = searchField.getText();
        boolean found = false;

        for (int i = 0; i < contacts.size(); i++) {
            if (contacts.get(i).name.equalsIgnoreCase(name)) {
                contacts.remove(i);
                displayArea.setText("Contact deleted successfully!\n");
                displayContacts();
                clearFields();
                found = true;
                break;
            }
        }

        if (!found) {
            displayArea.setText("Contact not found!");
        }
    }

    private void searchContact() {
        String name = searchField.getText();
        boolean found = false;

        for (Contact contact : contacts) {
            if (contact.name.equalsIgnoreCase(name)) {
                nameField.setText(contact.name);
                addressField.setText(contact.address);
                phoneField.setText(contact.phone);
                emailField.setText(contact.email);
                displayArea.setText("Contact found!");
                found = true;
                break;
            }
        }

        if (!found) {
            displayArea.setText("Contact not found!");
        }
    }

    private void clearFields() {
        nameField.setText("");
        addressField.setText("");
        phoneField.setText("");
        emailField.setText("");
        searchField.setText("");
    }

    private void displayContacts() {
        StringBuilder contactsList = new StringBuilder("Contacts:\n");
        for (Contact contact : contacts) {
            contactsList.append(contact.name).append(", ")
                    .append(contact.address).append(", ")
                    .append(contact.phone).append(", ")
                    .append(contact.email).append("\n");
        }
        displayArea.append(contactsList.toString());
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new AddressBookWithBounds().setVisible(true));
    }
}
