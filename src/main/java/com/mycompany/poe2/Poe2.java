/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.poe2;

/**
 *
 * @author khany
 */
import java.util.Scanner;
import java.util.ArrayList;
import java.util.Random;

import java.util.ArrayList;
import java.util.Random;
import java.util.Scanner;

class Poe2 {
    private final String firstName;
    private final String lastName;
    private final String username;
    private final String password;
    private final String cellPhoneNumber;

    public Poe2(String firstName, String lastName, String username,
                 String password, String cellPhoneNumber) {
        this.firstName = firstName;
        this.lastName = lastName;
        this.username = username;
        this.password = password;
        this.cellPhoneNumber = cellPhoneNumber;
    }

    public boolean checkUserName() {
        return username != null && username.contains("_") && username.length() <= 5;
    }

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

    public boolean checkCellPhoneNumber() {
        if (cellPhoneNumber == null) return false;
        return cellPhoneNumber.matches("^\\+[0-9]{2,3}[0-9]{7,10}$");
    }

    public String registerUser() {
        if (!checkUserName()) return "Username is not correctly formatted.";
        if (!checkPasswordComplexity()) return "Password is not correctly formatted.";
        if (!checkCellPhoneNumber()) return "Cell phone number is incorrectly formatted.";
         
        return "Username successfully captured.\nPassword successfully captured.\nCell phone number successfully added.";
    }

    public boolean loginUser(String enteredUsername, String enteredPassword) {
        if (username == null || password == null) return false;
        return username.equals(enteredUsername) && password.equals(enteredPassword);
    }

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
        
        Poe2 user = null;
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
            
            user = new Poe2(firstName, lastName, username, password, cellPhoneNumber);
            registrationStatus = user.registerUser();
            System.out.println(registrationStatus);
            
            if (!registrationStatus.contains("successfully")) {
                System.out.println("❌ Registration failed. Please correct the errors and try again.\n");
            }
            
        } while (!registrationStatus.contains("successfully"));
        
        System.out.println("\n✅ Registration completed successfully!");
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
                System.out.println("\n🎉 Login successful! Welcome to the system.");
            } else {
                System.out.println("Please try logging in again.\n");
            }
        }
        
        // === QUICKCHAT MESSAGING PHASE (Part 2) ===
        System.out.println("\n======================================");
        System.out.println("    Welcome to QuickChat");
        System.out.println("========================================");
        
        // Ask how many messages user wants to send
        System.out.print("\nHow many messages would you like to enter? ");
        int numMessages = Integer.parseInt(scanner.nextLine());
        
        // Create Message object
        Message messageSystem = new Message(numMessages);
        
        boolean running = true;
        while (running) {
            System.out.println("\n--- QuickChat Menu ---");
            System.out.println("1) Send Messages");
            System.out.println("2) Show recently sent messages");
            System.out.println("3) Quit");
            System.out.print("Select an option (1-3): ");
            
            String choice = scanner.nextLine();
            
            switch (choice) {
                case "1":
                    // Send Messages option
                    for (int i = 0; i < numMessages; i++) {
                        System.out.println("\n--- Message " + (i + 1) + " of " + numMessages + " ---");
                        
                        // Get recipient
                        System.out.print("Enter recipient cell number (e.g., +27718693002): ");
                        String recipient = scanner.nextLine();
                        
                        // Get message content
                        System.out.print("Enter your message (max 250 characters): ");
                        String content = scanner.nextLine();
                        
                        // Create and process message
                        String result = messageSystem.sendMessage(recipient, content);
                        System.out.println(result);
                        
                        // If message was too long, retry
                        while (result.contains("exceeds 250 characters")) {
                            System.out.print("Enter your message (max 250 characters): ");
                            content = scanner.nextLine();
                            result = messageSystem.sendMessage(recipient, content);
                            System.out.println(result);
                        }
                        
                        // Show message details
                        if (!result.contains("deleted") && !result.contains("disregarded")) {
                            System.out.println(messageSystem.printLastMessageDetails());
                        }
                    }
                    break;
                    
                case "2":
                    // Show recently sent messages
                    System.out.println("\n--- Recently Sent Messages ---");
                    System.out.println(messageSystem.printMessages());
                    break;
                    
                case "3":
                    // Quit
                    System.out.println("\nThank you for using QuickChat!");
                    System.out.println("Total messages sent: " + messageSystem.returnTotalMessagesSent());
                    running = false;
                    break;
                    
                default:
                    System.out.println("Invalid option. Please select 1, 2, or 3.");
            }
        }
        
        scanner.close();
    }
}

// ==================== MESSAGE CLASS ====================

class Message {
    private ArrayList<String> messageIDs;
    private ArrayList<String> messageHashes;
    private ArrayList<String> recipients;
    private ArrayList<String> messages;
    private ArrayList<Integer> messageNumbers;
    private int maxMessages;
    private int currentMessageCount;
    private int totalMessagesSent;
    private Random random;

    public Message(int maxMessages) {
        this.maxMessages = maxMessages;
        this.currentMessageCount = 0;
        this.totalMessagesSent = 0;
        this.random = new Random();
        
        this.messageIDs = new ArrayList<>();
        this.messageHashes = new ArrayList<>();
        this.recipients = new ArrayList<>();
        this.messages = new ArrayList<>();
        this.messageNumbers = new ArrayList<>();
    }

    // Check if message ID is valid (not more than 10 characters)
    public boolean checkMessageID(String messageID) {
        return messageID != null && messageID.length() <= 10;
    }

    // Check recipient cell number format
    public String checkRecipientCell(String cellNumber) {
        if (cellNumber == null || cellNumber.isEmpty()) {
            return "Cell phone number is incorrectly formatted or does not contain an international code. Please correct the number and try again.";
        }
        
        // Must start with + and be no more than 10 characters (excluding +)
        // Based on requirements: no more than 10 characters and contains international code
        if (!cellNumber.startsWith("+")) {
            return "Cell phone number is incorrectly formatted or does not contain an international code. Please correct the number and try again.";
        }
        
        String numberWithoutPlus = cellNumber.substring(1);
        if (numberWithoutPlus.length() > 10) {
            return "Cell phone number is incorrectly formatted or does not contain an international code. Please correct the number and try again.";
        }
        
        return "Cell phone number successfully captured.";
    }

    // Create message hash: first 2 digits of ID + ":" + message number + ":" + first word + last word (UPPERCASE)
    public String createMessageHash(String messageID, int messageNum, String message) {
        String firstTwoOfID = messageID.substring(0, 2);
        
        // Extract first and last words
        String[] words = message.trim().split("\\s+");
        String firstWord = words[0].toUpperCase();
        String lastWord = words[words.length - 1].toUpperCase();
        
        // Remove punctuation from last word
        lastWord = lastWord.replaceAll("[^A-Z]", "");
        
        return firstTwoOfID + ":" + messageNum + ":" + firstWord + lastWord;
    }

    // Send message with user options
    public String sendMessage(String recipient, String messageContent) {
        Scanner scanner = new Scanner(System.in);
        
        // Check message length
        if (messageContent.length() > 250) {
            int excess = messageContent.length() - 250;
            return "Message exceeds 250 characters by " + excess + "; please reduce the size.";
        }
        
        // Check recipient
        String recipientCheck = checkRecipientCell(recipient);
        if (!recipientCheck.contains("successfully")) {
            return recipientCheck;
        }
        
        // Generate message ID (10-digit random number)
        String messageID = generateMessageID();
        
        // Create message hash
        String messageHash = createMessageHash(messageID, currentMessageCount + 1, messageContent);
        
        // Store temporarily
        this.messageIDs.add(messageID);
        this.messageHashes.add(messageHash);
        this.recipients.add(recipient);
        this.messages.add(messageContent);
        this.messageNumbers.add(currentMessageCount + 1);
        
        // Ask user what to do
        System.out.println("\nMessage prepared. Choose an option:");
        System.out.println("1) Send Message");
        System.out.println("2) Disregard Message (Press 0 to delete)");
        System.out.println("3) Store Message to send later");
        System.out.print("Select option (1-3): ");
        
        String option = scanner.nextLine();
        
        switch (option) {
            case "1":
                totalMessagesSent++;
                currentMessageCount++;
                return "Message successfully sent.";
                
            case "2":
            case "0":
                // Remove the last added message
                removeLastMessage();
                return "Press 0 to delete the message.";
                
            case "3":
                currentMessageCount++;
                return "Message successfully stored.";
                
            default:
                totalMessagesSent++;
                currentMessageCount++;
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

    // Remove last message from storage
    private void removeLastMessage() {
        if (!messageIDs.isEmpty()) {
            int lastIndex = messageIDs.size() - 1;
            messageIDs.remove(lastIndex);
            messageHashes.remove(lastIndex);
            recipients.remove(lastIndex);
            messages.remove(lastIndex);
            messageNumbers.remove(lastIndex);
        }
    }

    // Print all messages
    public String printMessages() {
        if (totalMessagesSent == 0) {
            return "No messages have been sent yet.";
        }
        
        StringBuilder sb = new StringBuilder();
        sb.append("Total messages sent: ").append(totalMessagesSent).append("\n\n");
        
        for (int i = 0; i < messageIDs.size(); i++) {
            sb.append("--- Message ").append(i + 1).append(" ---\n");
            sb.append("Message ID: ").append(messageIDs.get(i)).append("\n");
            sb.append("Message Hash: ").append(messageHashes.get(i)).append("\n");
            sb.append("Recipient: ").append(recipients.get(i)).append("\n");
            sb.append("Message: ").append(messages.get(i)).append("\n\n");
        }
        
        return sb.toString();
    }

    // Print last message details (after sending)
    public String printLastMessageDetails() {
        if (messageIDs.isEmpty()) {
            return "";
        }
        
        int lastIndex = messageIDs.size() - 1;
        StringBuilder sb = new StringBuilder();
        sb.append("\n--- Message Details ---\n");
        sb.append("Message ID: ").append(messageIDs.get(lastIndex)).append("\n");
        sb.append("Message Hash: ").append(messageHashes.get(lastIndex)).append("\n");
        sb.append("Recipient: ").append(recipients.get(lastIndex)).append("\n");
        sb.append("Message: ").append(messages.get(lastIndex)).append("\n");
        
        return sb.toString();
    }

    // Return total number of messages sent
    public int returnTotalMessagesSent() {
        return totalMessagesSent;
    }

    // Store message in JSON format (research component)
    public String storeMessage() {
        // Simple JSON representation
        if (messageIDs.isEmpty()) {
            return "No messages to store.";
        }
        
        StringBuilder json = new StringBuilder();
        json.append("[\n");
        
        for (int i = 0; i < messageIDs.size(); i++) {
            json.append("  {\n");
            json.append("    \"messageID\": \"").append(messageIDs.get(i)).append("\",\n");
            json.append("    \"messageHash\": \"").append(messageHashes.get(i)).append("\",\n");
            json.append("    \"recipient\": \"").append(recipients.get(i)).append("\",\n");
            json.append("    \"message\": \"").append(messages.get(i)).append("\",\n");
            json.append("    \"messageNumber\": ").append(messageNumbers.get(i)).append("\n");
            json.append("  }");
            
            if (i < messageIDs.size() - 1) {
                json.append(",");
            }
            json.append("\n");
        }
        
        json.append("]");
        return json.toString();
    }
}

