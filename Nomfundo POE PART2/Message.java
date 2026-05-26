import java.util.ArrayList;
import java.util.Random;

public class Message {

    private String messageID;
    private int numMessagesSent;
    private String recipient;
    private String message;
    private String messageHash;
    private String status;

    private static int totalMessagesSent = 0;
    private static ArrayList<Message> sentMessages = new ArrayList<>();

    public Message(int numMessagesSent, String recipient, String message) {
        this.numMessagesSent = numMessagesSent;
        this.recipient       = recipient;
        this.message         = message;
        this.messageID       = generateMessageID();
        this.messageHash     = createMessageHash();
    }

    private String generateMessageID() {
        Random rand = new Random();
        long id = (long)(rand.nextDouble() * 9_000_000_000L) + 1_000_000_000L;
        return String.valueOf(id);
    }

    public boolean checkMessageID() {
        return messageID.length() <= 10;
    }

    public String checkRecipientCell() {
        if (recipient.startsWith("+")) {
            return "Cell phone number successfully captured.";
        } else {
            return "Cell phone number is incorrectly formatted or does not contain an " +
                   "international code. Please correct the number and try again.";
        }
    }

    public String createMessageHash() {
        String idPrefix = messageID.substring(0, 2);
        String[] words  = message.trim().split("\\s+");
        String first    = words[0].replaceAll("[^a-zA-Z0-9]", "");
        String last     = words[words.length - 1].replaceAll("[^a-zA-Z0-9]", "");
        this.messageHash = (idPrefix + ":" + numMessagesSent + ":" + first + last).toUpperCase();
        return this.messageHash;
    }

    public String checkMessageLength() {
        if (message.length() <= 250) {
            return "Message ready to send.";
        } else {
            int excess = message.length() - 250;
            return "Message exceeds 250 characters by " + excess + "; please reduce the size.";
        }
    }

    public String SentMessage(int choice) {
        switch (choice) {
            case 1:
                this.status = "Sent";
                totalMessagesSent++;
                sentMessages.add(this);
                return "Message successfully sent.";
            case 2:
                this.status = "Disregarded";
                return "Press 0 to delete the message.";
            case 3:
                this.status = "Stored";
                return "Message successfully stored.";
            default:
                return "Invalid option. Please choose 1, 2, or 3.";
        }
    }

    public static String printMessages() {
        if (sentMessages.isEmpty()) {
            return "No messages sent yet.";
        }
        StringBuilder sb = new StringBuilder();
        for (Message m : sentMessages) {
            sb.append("Message ID: ").append(m.messageID).append("\n");
            sb.append("Message Hash: ").append(m.messageHash).append("\n");
            sb.append("Recipient: ").append(m.recipient).append("\n");
            sb.append("Message: ").append(m.message).append("\n");
            sb.append("----------------------------\n");
        }
        return sb.toString();
    }

    public static int returnTotalMessages() {
        return totalMessagesSent;
    }

    public String getMessageID()    { return messageID; }
    public String getRecipient()    { return recipient; }
    public String getMessage()      { return message; }
    public String getMessageHash()  { return messageHash; }
    public int getNumMessagesSent() { return numMessagesSent; }
    public String getStatus()       { return status; }
}
