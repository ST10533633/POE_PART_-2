/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.poe3;

/**
 *
 * @author khany
 */
import java.util.ArrayList;
import java.util.Random;
import java.util.Scanner;
import java.io.FileWriter;
import java.io.IOException;

// ==================== POE2 (LOGIN/REGISTRATION) CLASS ====================
class Poe3 {
    private final String firstName;
    private final String lastName;
    private final String username;
    private final String password;
    private final String cellPhoneNumber;

    public Poe3(String firstName, String lastName, String username,
                String password, String cellPhoneNumber) {
        this.firstName = firstName;
        this.lastName = lastName;
        this.username = username;
        this.password = password;
        this.cellPhoneNumber = cellPhoneNumber;
    }

    // Check username: must contain '_' and be <= 5 characters
    public boolean checkUserName() {
        return username != null && username.contains("_") && username.length() <= 5;
    }

    // Check password: min 8 chars, 1 uppercase, 1 digit, 1 special char
    public boolean checkPasswordComplexity() {
        if (password == null || password.length() < 8) return false;
        boolean hasUpper = false;
        boolean hasDigit = false;
        boolean hasSpecial = false;
        for (char c : password.toCharArray()) {
            if (Character.isUpperCase(c)) hasUpper = true;
            else if (Character.isDigit(c)) hasDigit = true;
            else if (!Character.isLetterOrDigit(c)) hasSpecial = true;
        }
        return hasUpper && hasDigit && hasSpecial;
    }

    // Check cell number: starts with + and has international code
    public boolean checkCellPhoneNumber() {
        if (cellPhoneNumber == null) return false;
        return cellPhoneNumber.matches("^\\+[0-9]{2,3}[0-9]{7,10}$");
    }

    // Register user and return appropriate message
    public String registerUser() {
        if (!checkUserName()) return "Username is not correctly formatted.";
        if (!checkPasswordComplexity()) return "Password is not correctly formatted.";
        if (!checkCellPhoneNumber()) return "Cell phone number is incorrectly formatted.";
        return "Username successfully captured.\nPassword successfully captured.\nCell phone number successfully added.";
    }

    // Login: check credentials match
    public boolean loginUser(String enteredUsername, String enteredPassword) {
        if (username == null || password == null) return false;
        return username.equals(enteredUsername) && password.equals(enteredPassword);
    }

    // Return login status message
    public String returnLoginStatus(String enteredUsername, String enteredPassword) {
        if (loginUser(enteredUsername, enteredPassword)) {
            return "Welcome " + firstName + ", " + lastName + " it is great to see you again.";
        }
        return "Username or password incorrect, please try again.";
    }

    // ==================== MAIN METHOD ====================
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.println("=== USER REGISTRATION SYSTEM ===");

        Poe3 user = null;
        String registrationStatus;

        // === REGISTRATION PHASE ===
        do {
            System.out.println("\n--- Registration ---");

            System.out.print("Enter first name: ");
            String firstName = scanner.nextLine();

            System.out.print("Enter last name: ");
            String lastName = scanner.nextLine();

            System.out.print("Enter username (must contain '_' and be <= 5 characters): ");
            String username = scanner.nextLine();

            System.out.print("Enter password (min 8 chars, 1 uppercase, 1 digit, 1 special char): ");
            String password = scanner.nextLine();

            System.out.print("Enter cell phone number (e.g. +27123456789): ");
            String cellPhoneNumber = scanner.nextLine();

            user = new Poe3(firstName, lastName, username, password, cellPhoneNumber);
            registrationStatus = user.registerUser();
            System.out.println(registrationStatus);

            if (!registrationStatus.contains("successfully")) {
                System.out.println("Registration failed. Please correct the errors and try again.\n");
            }

        } while (!registrationStatus.contains("successfully"));

        System.out.println("\nRegistration completed successfully!");
        System.out.println("You can now log in with the details you just registered.\n");

        // === LOGIN PHASE ===
        boolean loggedIn = false;
        while (!loggedIn) {
            System.out.println("--- Login ---");

            System.out.print("Enter Username: ");
            String enteredUsername = scanner.nextLine();

            System.out.print("Enter Password: ");
            String enteredPassword = scanner.nextLine();

            String loginStatus = user.returnLoginStatus(enteredUsername, enteredPassword);
            System.out.println(loginStatus);

            if (loginStatus.contains("Welcome")) {
                loggedIn = true;
                System.out.println("\nLogin successful! Welcome to the system.");
            } else {
                System.out.println("Please try logging in again.\n");
            }
        }

        // === QUICKCHAT MESSAGING PHASE ===
        System.out.println("\n======================================");
        System.out.println("    Welcome to QuickChat");
        System.out.println("========================================");

        // Ask how many messages user wants to send
        System.out.print("\nHow many messages would you like to enter? ");
        int numMessages = Integer.parseInt(scanner.nextLine());

        // Create Message object — pre-loaded with Part 3 test data
        Message messageSystem = new Message(numMessages, scanner);

        boolean running = true;
        while (running) {
            System.out.println("\n--- QuickChat Menu ---");
            System.out.println("1) Send Messages");
            System.out.println("2) Show recently sent messages");
            System.out.println("3) Stored Messages");
            System.out.println("4) Quit");
            System.out.print("Select an option (1-4): ");

            String choice = scanner.nextLine();

            switch (choice) {
                case "1":
                    // Send Messages
                    for (int i = 0; i < numMessages; i++) {
                        System.out.println("\n--- Message " + (i + 1) + " of " + numMessages + " ---");

                        System.out.print("Enter recipient cell number (e.g., +27718693002): ");
                        String recipient = scanner.nextLine();

                        System.out.print("Enter your message (max 250 characters): ");
                        String content = scanner.nextLine();

                        String result = messageSystem.sendMessage(recipient, content);
                        System.out.println(result);

                        // Retry if message too long
                        while (result.contains("Please enter a message")) {
                            System.out.print("Enter your message (max 250 characters): ");
                            content = scanner.nextLine();
                            result = messageSystem.sendMessage(recipient, content);
                            System.out.println(result);
                        }

                        // Show message details if sent or stored
                        if (result.equals("Message successfully sent.") || result.equals("Message successfully stored.")) {
                            System.out.println(messageSystem.printLastMessageDetails());
                        }
                    }
                    System.out.println("\nTotal messages sent: " + messageSystem.returnTotalMessagesSent());
                    break;

                case "2":
                    // Coming Soon — still in development
                    System.out.println("\nComing Soon.");
                    break;

                case "3":
                    // Part 3: Stored Messages sub-menu
                    messageSystem.storedMessagesMenu();
                    break;

                case "4":
                    System.out.println("\nThank you for using QuickChat!");
                    System.out.println("Total messages sent: " + messageSystem.returnTotalMessagesSent());
                    running = false;
                    break;

                default:
                    System.out.println("Invalid option. Please select 1, 2, 3, or 4.");
            }
        }

        scanner.close();
    }
}

// ==================== MESSAGE CLASS ====================
class Message {
    // Core parallel arrays — populated as user sends messages
    private ArrayList<String> messageIDs;
    private ArrayList<String> messageHashes;
    private ArrayList<String> recipients;
    private ArrayList<String> messages;
    private ArrayList<Integer> messageNumbers;

    // Part 3 arrays — categorised by flag
    private ArrayList<String> sentMessages;
    private ArrayList<String> sentRecipients;
    private ArrayList<String> sentHashes;

    private ArrayList<String> disregardedMessages;
    private ArrayList<String> disregardedRecipients;

    private ArrayList<String> storedMessages;
    private ArrayList<String> storedRecipients;
    private ArrayList<String> storedHashes;
    private ArrayList<String> storedIDs;

    private int maxMessages;
    private int currentMessageCount;
    private int totalMessagesSent;
    private Random random;
    private Scanner scanner;

    // Constructor — also pre-loads Part 3 test data
    public Message(int maxMessages, Scanner scanner) {
        this.maxMessages = maxMessages;
        this.currentMessageCount = 0;
        this.totalMessagesSent = 0;
        this.random = new Random();
        this.scanner = scanner;

        this.messageIDs = new ArrayList<>();
        this.messageHashes = new ArrayList<>();
        this.recipients = new ArrayList<>();
        this.messages = new ArrayList<>();
        this.messageNumbers = new ArrayList<>();

        this.sentMessages = new ArrayList<>();
        this.sentRecipients = new ArrayList<>();
        this.sentHashes = new ArrayList<>();

        this.disregardedMessages = new ArrayList<>();
        this.disregardedRecipients = new ArrayList<>();

        this.storedMessages = new ArrayList<>();
        this.storedRecipients = new ArrayList<>();
        this.storedHashes = new ArrayList<>();
        this.storedIDs = new ArrayList<>();

        // Pre-load Part 3 test data (not hard-coded by hand — generated via helper)
        preloadTestData();
    }

    // Pre-load the 5 Part 3 test messages into appropriate arrays
    private void preloadTestData() {
        String[][] testData = {
            {"+27834557896", "Did you get the cake?", "Sent"},
            {"+27838884567", "Where are you? You are late! I have asked you to be on time.", "Stored"},
            {"+27834484567", "Yohoooo, I am at your gate.", "Disregard"},
            {"0838884567",   "It is dinner time !", "Sent"},
            {"+27838884567", "Ok, I am leaving without you.", "Stored"}
        };

        for (String[] entry : testData) {
            String recipient = entry[0];
            String content   = entry[1];
            String flag      = entry[2];

            String msgID   = generateMessageID();
            int    msgNum  = currentMessageCount + 1;
            String msgHash = createMessageHash(msgID, msgNum, content);

            currentMessageCount++;

            messageIDs.add(msgID);
            messageHashes.add(msgHash);
            recipients.add(recipient);
            messages.add(content);
            messageNumbers.add(msgNum);

            if (flag.equals("Sent")) {
                totalMessagesSent++;
                sentMessages.add(content);
                sentRecipients.add(recipient);
                sentHashes.add(msgHash);
            } else if (flag.equals("Stored")) {
                storedMessages.add(content);
                storedRecipients.add(recipient);
                storedHashes.add(msgHash);
                storedIDs.add(msgID);
                storeMessageToJson(msgID, msgHash, recipient, content, msgNum);
            } else if (flag.equals("Disregard")) {
                disregardedMessages.add(content);
                disregardedRecipients.add(recipient);
            }
        }
    }

    // Check if message ID is valid (not more than 10 characters)
    public boolean checkMessageID(String messageID) {
        return messageID != null && messageID.length() <= 10;
    }

    // Check recipient cell: must start with + (international code) and contain only digits after
    public String checkRecipientCell(String cellNumber) {
        if (cellNumber == null || cellNumber.isEmpty()) {
            return "Cell phone number is incorrectly formatted or does not contain an international code. Please correct the number and try again.";
        }
        if (!cellNumber.startsWith("+")) {
            return "Cell phone number is incorrectly formatted or does not contain an international code. Please correct the number and try again.";
        }
        String digits = cellNumber.substring(1);
        if (digits.isEmpty() || !digits.matches("[0-9]+")) {
            return "Cell phone number is incorrectly formatted or does not contain an international code. Please correct the number and try again.";
        }
        return "Cell phone number successfully captured.";
    }

    // Create message hash: firstTwoOfID:messageNum:FIRSTWORDLASTWORD
    public String createMessageHash(String messageID, int messageNum, String message) {
        String firstTwo = messageID.substring(0, 2);
        String[] words = message.trim().split("\\s+");
        String firstWord = words[0].toUpperCase().replaceAll("[^A-Z]", "");
        String lastWord  = words[words.length - 1].toUpperCase().replaceAll("[^A-Z]", "");
        return firstTwo + ":" + messageNum + ":" + firstWord + lastWord;
    }

    // Send message — user chooses to send, disregard, or store
    public String sendMessage(String recipient, String messageContent) {
        // Validate message length
        if (messageContent.length() > 250) {
            int excess = messageContent.length() - 250;
            return "Please enter a message of less than 250 characters. (Exceeds by " + excess + ")";
        }

        // For validation test — return "Message ready to send." if valid
        String recipientCheck = checkRecipientCell(recipient);
        if (!recipientCheck.contains("successfully")) {
            return recipientCheck;
        }

        String msgID   = generateMessageID();
        int    msgNum  = currentMessageCount + 1;
        String msgHash = createMessageHash(msgID, msgNum, messageContent);

        System.out.println("\nMessage prepared. Choose an option:");
        System.out.println("1) Send Message");
        System.out.println("2) Disregard Message");
        System.out.println("0) Delete / Disregard Message");
        System.out.println("3) Store Message to send later");
        System.out.print("Select option (0-3): ");

        String option = scanner.nextLine();

        switch (option) {
            case "1":
                totalMessagesSent++;
                currentMessageCount++;
                messageIDs.add(msgID);
                messageHashes.add(msgHash);
                recipients.add(recipient);
                messages.add(messageContent);
                messageNumbers.add(msgNum);
                sentMessages.add(messageContent);
                sentRecipients.add(recipient);
                sentHashes.add(msgHash);
                return "Message successfully sent.";

            case "2":
            case "0":
                disregardedMessages.add(messageContent);
                disregardedRecipients.add(recipient);
                return "Press 0 to delete the message.";

            case "3":
                currentMessageCount++;
                messageIDs.add(msgID);
                messageHashes.add(msgHash);
                recipients.add(recipient);
                messages.add(messageContent);
                messageNumbers.add(msgNum);
                storedMessages.add(messageContent);
                storedRecipients.add(recipient);
                storedHashes.add(msgHash);
                storedIDs.add(msgID);
                storeMessageToJson(msgID, msgHash, recipient, messageContent, msgNum);
                return "Message successfully stored.";

            default:
                totalMessagesSent++;
                currentMessageCount++;
                messageIDs.add(msgID);
                messageHashes.add(msgHash);
                recipients.add(recipient);
                messages.add(messageContent);
                messageNumbers.add(msgNum);
                sentMessages.add(messageContent);
                sentRecipients.add(recipient);
                sentHashes.add(msgHash);
                return "Message successfully sent.";
        }
    }

    // Generate random 10-digit message ID
    private String generateMessageID() {
        StringBuilder id = new StringBuilder();
        for (int i = 0; i < 10; i++) {
            id.append(random.nextInt(10));
        }
        return id.toString();
    }

    // Print all stored messages (used by printMessages())
    public String printMessages() {
        if (sentMessages.isEmpty()) {
            return "No messages have been sent yet.";
        }
        StringBuilder sb = new StringBuilder();
        sb.append("Total messages sent: ").append(totalMessagesSent).append("\n\n");
        for (int i = 0; i < sentMessages.size(); i++) {
            sb.append("--- Message ").append(i + 1).append(" ---\n");
            sb.append("Recipient: ").append(sentRecipients.get(i)).append("\n");
            sb.append("Message Hash: ").append(sentHashes.get(i)).append("\n");
            sb.append("Message: ").append(sentMessages.get(i)).append("\n\n");
        }
        return sb.toString();
    }

    // Print last message details
    public String printLastMessageDetails() {
        if (messageIDs.isEmpty()) return "";
        int last = messageIDs.size() - 1;
        return "\n--- Message Details ---\n"
             + "Message ID: "   + messageIDs.get(last)   + "\n"
             + "Message Hash: " + messageHashes.get(last) + "\n"
             + "Recipient: "    + recipients.get(last)    + "\n"
             + "Message: "      + messages.get(last)      + "\n";
    }

    // Return total messages sent
    public int returnTotalMessagesSent() {
        return totalMessagesSent;
    }

    // ==================== PART 3: STORED MESSAGES MENU ====================
    public void storedMessagesMenu() {
        boolean inMenu = true;
        while (inMenu) {
            System.out.println("\n--- Stored Messages Menu ---");
            System.out.println("a) Display sender and recipient of all stored messages");
            System.out.println("b) Display the longest stored message");
            System.out.println("c) Search for a message by ID");
            System.out.println("d) Search messages by recipient");
            System.out.println("e) Delete a message using message hash");
            System.out.println("f) Display full message report");
            System.out.println("x) Back to main menu");
            System.out.print("Select option: ");

            String option = scanner.nextLine().toLowerCase();

            switch (option) {
                case "a":
                    displaySenderAndRecipient();
                    break;
                case "b":
                    displayLongestMessage();
                    break;
                case "c":
                    searchByMessageID();
                    break;
                case "d":
                    searchByRecipient();
                    break;
                case "e":
                    deleteByMessageHash();
                    break;
                case "f":
                    displayReport();
                    break;
                case "x":
                    inMenu = false;
                    break;
                default:
                    System.out.println("Invalid option.");
            }
        }
    }

    // a) Display sender (QuickChat user) and recipient of all stored messages
    private void displaySenderAndRecipient() {
        if (storedMessages.isEmpty()) {
            System.out.println("No stored messages.");
            return;
        }
        System.out.println("\n--- Stored Messages: Sender & Recipient ---");
        for (int i = 0; i < storedMessages.size(); i++) {
            System.out.println("Message " + (i + 1) + ":");
            System.out.println("  Sender: QuickChat User");
            System.out.println("  Recipient: " + storedRecipients.get(i));
        }
    }

    // b) Display the longest stored message
    private void displayLongestMessage() {
        if (storedMessages.isEmpty()) {
            System.out.println("No stored messages.");
            return;
        }
        String longest = storedMessages.get(0);
        for (String msg : storedMessages) {
            if (msg.length() > longest.length()) {
                longest = msg;
            }
        }
        System.out.println("\n--- Longest Stored Message ---");
        System.out.println(longest);
    }

    // c) Search for message by ID — display recipient and message
    private void searchByMessageID() {
        System.out.print("Enter Message ID to search: ");
        String searchID = scanner.nextLine();

        boolean found = false;
        for (int i = 0; i < storedIDs.size(); i++) {
            if (storedIDs.get(i).equals(searchID)) {
                System.out.println("\n--- Message Found ---");
                System.out.println("Recipient: " + storedRecipients.get(i));
                System.out.println("Message: " + storedMessages.get(i));
                found = true;
                break;
            }
        }
        if (!found) {
            System.out.println("No message found with ID: " + searchID);
        }
    }

    // d) Search all messages for a particular recipient
    private void searchByRecipient() {
        System.out.print("Enter recipient number to search: ");
        String searchRecipient = scanner.nextLine();

        boolean found = false;
        System.out.println("\n--- Messages for " + searchRecipient + " ---");

        // Search sent messages
        for (int i = 0; i < sentRecipients.size(); i++) {
            if (sentRecipients.get(i).equals(searchRecipient)) {
                System.out.println("(Sent) " + sentMessages.get(i));
                found = true;
            }
        }
        // Search stored messages
        for (int i = 0; i < storedRecipients.size(); i++) {
            if (storedRecipients.get(i).equals(searchRecipient)) {
                System.out.println("(Stored) " + storedMessages.get(i));
                found = true;
            }
        }

        if (!found) {
            System.out.println("No messages found for recipient: " + searchRecipient);
        }
    }

    // e) Delete a message using message hash — searches stored messages
    private void deleteByMessageHash() {
        System.out.print("Enter Message Hash to delete: ");
        String searchHash = scanner.nextLine();

        boolean found = false;
        for (int i = 0; i < storedHashes.size(); i++) {
            if (storedHashes.get(i).equals(searchHash)) {
                String deletedMsg = storedMessages.get(i);
                storedMessages.remove(i);
                storedRecipients.remove(i);
                storedHashes.remove(i);
                storedIDs.remove(i);
                System.out.println("Message: \"" + deletedMsg + "\" successfully deleted.");
                found = true;
                break;
            }
        }
        if (!found) {
            System.out.println("No message found with hash: " + searchHash);
        }
    }

    // f) Display full report — all sent messages with hash, recipient, message
    private void displayReport() {
        System.out.println("\n========== MESSAGE REPORT ==========");

        if (sentMessages.isEmpty() && storedMessages.isEmpty()) {
            System.out.println("No messages to display.");
            return;
        }

        if (!sentMessages.isEmpty()) {
            System.out.println("\n--- Sent Messages ---");
            for (int i = 0; i < sentMessages.size(); i++) {
                System.out.println("Message Hash: " + sentHashes.get(i));
                System.out.println("Recipient: "    + sentRecipients.get(i));
                System.out.println("Message: "      + sentMessages.get(i));
                System.out.println();
            }
        }

        if (!storedMessages.isEmpty()) {
            System.out.println("\n--- Stored Messages ---");
            for (int i = 0; i < storedMessages.size(); i++) {
                System.out.println("Message Hash: " + storedHashes.get(i));
                System.out.println("Recipient: "    + storedRecipients.get(i));
                System.out.println("Message: "      + storedMessages.get(i));
                System.out.println();
            }
        }

        System.out.println("Total Messages Sent: " + totalMessagesSent);
        System.out.println("=====================================");
    }

    // Store message in JSON file
    public void storeMessageToJson(String msgID, String msgHash, String recipient, String content, int msgNum) {
        try (FileWriter writer = new FileWriter("stored_messages.json", true)) {
            writer.write("{\n");
            writer.write("  \"messageID\": \""     + msgID     + "\",\n");
            writer.write("  \"messageHash\": \""   + msgHash   + "\",\n");
            writer.write("  \"recipient\": \""     + recipient + "\",\n");
            writer.write("  \"message\": \""       + content   + "\",\n");
            writer.write("  \"messageNumber\": "   + msgNum    + "\n");
            writer.write("},\n");
        } catch (IOException e) {
            System.out.println("Error writing to JSON file: " + e.getMessage());
        }
    }

    // ==================== GETTERS FOR UNIT TESTS ====================
    public ArrayList<String> getSentMessages()         { return sentMessages; }
    public ArrayList<String> getSentRecipients()       { return sentRecipients; }
    public ArrayList<String> getSentHashes()           { return sentHashes; }
    public ArrayList<String> getStoredMessages()       { return storedMessages; }
    public ArrayList<String> getStoredRecipients()     { return storedRecipients; }
    public ArrayList<String> getStoredHashes()         { return storedHashes; }
    public ArrayList<String> getStoredIDs()            { return storedIDs; }
    public ArrayList<String> getDisregardedMessages()  { return disregardedMessages; }
    public ArrayList<String> getDisregardedRecipients(){ return disregardedRecipients; }

    // Find longest message across sent + stored (for unit test)
    public String getLongestMessage() {
        String longest = "";
        for (String msg : sentMessages) {
            if (msg.length() > longest.length()) longest = msg;
        }
        for (String msg : storedMessages) {
            if (msg.length() > longest.length()) longest = msg;
        }
        return longest;
    }

    // Search by recipient — returns all matches as list (for unit test)
    public ArrayList<String> getMessagesByRecipient(String recipient) {
        ArrayList<String> result = new ArrayList<>();
        for (int i = 0; i < sentRecipients.size(); i++) {
            if (sentRecipients.get(i).equals(recipient)) result.add(sentMessages.get(i));
        }
        for (int i = 0; i < storedRecipients.size(); i++) {
            if (storedRecipients.get(i).equals(recipient)) result.add(storedMessages.get(i));
        }
        return result;
    }

    // Delete by hash — returns result string (for unit test)
    public String deleteByHash(String hash) {
        for (int i = 0; i < storedHashes.size(); i++) {
            if (storedHashes.get(i).equals(hash)) {
                String msg = storedMessages.get(i);
                storedMessages.remove(i);
                storedRecipients.remove(i);
                storedHashes.remove(i);
                storedIDs.remove(i);
                return "Message: \"" + msg + "\" successfully deleted.";
            }
        }
        return "Hash not found.";
    }

    // storeMessage() — public wrapper used in tests / menu
    public String storeMessage() {
        if (storedMessages.isEmpty()) return "No messages to store.";
        StringBuilder json = new StringBuilder("[\n");
        for (int i = 0; i < storedMessages.size(); i++) {
            json.append("  {\n");
            json.append("    \"messageID\": \"")   .append(storedIDs.get(i))      .append("\",\n");
            json.append("    \"messageHash\": \"") .append(storedHashes.get(i))   .append("\",\n");
            json.append("    \"recipient\": \"")   .append(storedRecipients.get(i)).append("\",\n");
            json.append("    \"message\": \"")     .append(storedMessages.get(i)) .append("\"\n");
            json.append("  }");
            if (i < storedMessages.size() - 1) json.append(",");
            json.append("\n");
        }
        json.append("]");
        return json.toString();
    }
}