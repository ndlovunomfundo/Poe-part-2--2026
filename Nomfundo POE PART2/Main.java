import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        // ==================== PART 1: REGISTRATION ====================
        System.out.println("--- Register ---");
        System.out.print("First name: ");
        String firstName = input.nextLine();

        System.out.print("Last name: ");
        String lastName = input.nextLine();

        System.out.print("Username (must contain _ and be 5 chars or less): ");
        String username = input.nextLine();

        System.out.print("Password (8+ chars, capital, number, special char): ");
        String password = input.nextLine();

        System.out.print("Phone number (+27 followed by 9 digits): ");
        String phone = input.nextLine();

        Login login = new Login();
        String registrationResult = login.registerUser(username, password, phone, firstName, lastName);
        System.out.println(registrationResult);

        if (!registrationResult.startsWith("Registration successful")) {
            input.close();
            return;
        }

        // ==================== PART 1: LOGIN ====================
        System.out.println("\n--- Login ---");
        System.out.print("Enter username: ");
        String loginUsername = input.nextLine();

        System.out.print("Enter password: ");
        String loginPassword = input.nextLine();

        String loginResult = login.returnLoginStatus(loginUsername, loginPassword);
        System.out.println(loginResult);

        if (!loginResult.startsWith("Welcome back")) {
            input.close();
            return;
        }

        // ==================== PART 2: QUICKCHAT ====================
        System.out.println("\nWelcome to QuickChat.");
        System.out.print("How many messages would you like to send? ");
        int numMessages  = Integer.parseInt(input.nextLine().trim());
        int messageCount = 0;
        boolean running  = true;

        while (running) {
            System.out.println("\n--- Menu ---");
            System.out.println("1) Send Messages");
            System.out.println("2) Show recently sent messages");
            System.out.println("3) Quit");
            System.out.print("Choose an option: ");
            String menuChoice = input.nextLine().trim();

            switch (menuChoice) {
                case "1":
                    if (messageCount >= numMessages) {
                        System.out.println("You have reached your message limit of " + numMessages + ".");
                        break;
                    }

                    System.out.print("Enter recipient cell number (+27XXXXXXXXX): ");
                    String recipient = input.nextLine().trim();

                    System.out.print("Enter your message: ");
                    String messageText = input.nextLine().trim();

                    messageCount++;
                    Message msg = new Message(messageCount, recipient, messageText);

                    System.out.println(msg.checkMessageLength());
                    if (messageText.length() > 250) {
                        messageCount--;
                        break;
                    }

                    System.out.println(msg.checkRecipientCell());
                    System.out.println("Message ID generated: " + msg.getMessageID());
                    System.out.println("Message Hash: " + msg.getMessageHash());

                    System.out.println("\nWhat would you like to do?");
                    System.out.println("1) Send Message");
                    System.out.println("2) Disregard Message");
                    System.out.println("3) Store Message to send later");
                    System.out.print("Choose an option: ");
                    int sendChoice = Integer.parseInt(input.nextLine().trim());
                    System.out.println(msg.SentMessage(sendChoice));
                    break;

                case "2":
                    System.out.println("Coming Soon.");
                    break;

                case "3":
                    running = false;
                    break;

                default:
                    System.out.println("Invalid option. Please choose 1, 2, or 3.");
            }
        }

        System.out.println("\n===== Sent Messages =====");
        System.out.println(Message.printMessages());
        System.out.println("Total messages sent: " + Message.returnTotalMessages());

        input.close();
    }
}
