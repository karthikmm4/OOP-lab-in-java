
import java.util.Scanner;

class Email {

    private String email;

   
    Email(String email) {
        this.email = email.trim();
    }

    // Display length
    public void displayLength() {
        System.out.println("Email Length: " + email.length());
    }

    // Extract username
    public void displayUsername() {

        int at = email.indexOf('@');

        if (at > 0) {
            System.out.println(
                    "Username: " + email.substring(0, at)
            );
        } else {
            System.out.println("Invalid Email");
        }
    }

    // Extract and compare domain
    public void displayDomain() {

        int at = email.indexOf('@');

        if (at > 0 && at == email.lastIndexOf('@')
                && at < email.length() - 1) {

            String domain = email.substring(at + 1);

            System.out.println("Domain: " + domain);

            if (domain.equalsIgnoreCase("bmsce.ac.in")) {
                System.out.println("Belongs to BMSCE");
            } else {
                System.out.println("Does not belong to BMSCE");
            }

        } else {
            System.out.println("Invalid Email");
        }
    }

    // Convert to lowercase
    public void convertLowercase() {
        System.out.println(
                "Lowercase Email: " + email.toLowerCase()
        );
    }

    // Check prefix
    public void checkPrefix(String prefix) {

        if (email.startsWith(prefix)) {
            System.out.println("Email starts with given prefix");
        } else {
            System.out.println("Email does not start with given prefix");
        }
    }

    // Check suffix
    public void checkSuffix() {

        if (email.toLowerCase().endsWith("bmsce.ac.in")) {
            System.out.println("Email ends with valid domain");
        } else {
            System.out.println("Email does not end with valid domain");
        }
    }

    // Replace domain
    public void replaceDomain() {

        String updated = email.replaceAll(
                "(?i)bmsce\\.ac\\.in$",
                "cse.bmsce.ac.in"
        );

        System.out.println("Updated Email: " + updated);
    }

    // Check sequence
    public void checkSequence(String sequence) {

        if (email.contains(sequence)) {
            System.out.println("Email contains the sequence");
        } else {
            System.out.println("Email does not contain the sequence");
        }
    }

    // Display trimmed email
    public void displayTrimmedEmail() {
        System.out.println("Trimmed Email: " + email.trim());
    }

    // Compare two emails
    public void compareEmail(String email2) {

        if (email.equalsIgnoreCase(email2.trim())) {
            System.out.println("Both Email Addresses are Identical");
        } else {
            System.out.println("Email Addresses are Different");
        }
    }
}

public class EmailOperations {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter Email Address: ");
        String input = sc.nextLine();

        // Creating object
        Email e = new Email(input);

        System.out.println("\n--- Email Operations ---");

        // 1. Length
        e.displayLength();

        // 2. Username
        e.displayUsername();

        // 3. Domain
        e.displayDomain();

        // 4. Lowercase
        e.convertLowercase();

        // 5. Prefix
        System.out.print("\nEnter Prefix: ");
        String prefix = sc.nextLine();

        e.checkPrefix(prefix);

        // 6. Suffix
        e.checkSuffix();

        // 7. Replace domain
        e.replaceDomain();

        // 8. Contains
        System.out.print("\nEnter Sequence: ");
        String sequence = sc.nextLine();

        e.checkSequence(sequence);

        // 9. Trim
        e.displayTrimmedEmail();

        // 10. Compare
        System.out.print("\nEnter Another Email: ");
        String email2 = sc.nextLine();

        e.compareEmail(email2);

        sc.close();
    }
}
