/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/UnitTests/JUnit5TestClass.java to edit this template
 */

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;

import java.io.ByteArrayInputStream;
import java.util.ArrayList;
import java.util.Scanner;

import static org.junit.jupiter.api.Assertions.*;

class Poe3Test {

    private Message message;

    @BeforeEach
    void setUp() {
        String simulatedInput = "1\n";
        ByteArrayInputStream testInputStream = new ByteArrayInputStream(simulatedInput.getBytes());
        Scanner testScanner = new Scanner(testInputStream);
        message = new Message(5, testScanner);
    }

    // ==================== PART 2: MESSAGE LENGTH ====================

    @Test
    void testMessageLengthValid() {
        String validRecipient = "+27718693002";
        String shortMessage = "Hi Mike, can you join us for dinner tonight?";
        
        String result = message.sendMessage(validRecipient, shortMessage);
        assertEquals("Message successfully sent.", result);
    }

    @Test
    void testMessageLengthExceeds250() {
        String validRecipient = "+27718693002";
        String longMessage = "A".repeat(251);
        int excess = longMessage.length() - 250;
        String expectedErrorMessage = "Please enter a message of less than 250 characters. (Exceeds by " + excess + ")";
        
        String result = message.sendMessage(validRecipient, longMessage);
        assertEquals(expectedErrorMessage, result);
    }

    // ==================== PART 2: RECIPIENT CELL ====================

    @ParameterizedTest
    @CsvSource({
        "+27718693002, Cell phone number successfully captured.",
        "08575975889,  Cell phone number is incorrectly formatted or does not contain an international code. Please correct the number and try again.",
        "+27834557896, Cell phone number successfully captured.",
        "+441234567890, Cell phone number successfully captured.",
        "notANumber,   Cell phone number is incorrectly formatted or does not contain an international code. Please correct the number and try again."
    })
    void testCheckRecipientCell(String number, String expected) {
        assertEquals(expected, message.checkRecipientCell(number));
    }

    // ==================== PART 2: MESSAGE HASH ====================

    @Test
    void testMessageHashFormat() {
        String fakeID = "0012345678";
        String hash = message.createMessageHash(fakeID, 0, "Hi there tonight");
        assertEquals("00:0:HITONIGHT", hash);
    }

    @ParameterizedTest
    @CsvSource({
        "0012345678, 1, Hi Mike can you join us for dinner tonight?, 00:1:HITONIGHT",
        "0012345678, 2, Hi Keegan did you receive the payment?, 00:2:HIPAYMENT"
    })
    void testMessageHashLoopCases(String id, int num, String msg, String expected) {
        assertEquals(expected, message.createMessageHash(id, num, msg));
    }

    // ==================== PART 2: MESSAGE ID ====================

    @Test
    void testCheckMessageIDValid() {
        assertTrue(message.checkMessageID("1234567890")); 
    }

    @Test
    void testCheckMessageIDTooLong() {
        assertFalse(message.checkMessageID("12345678901")); 
    }

    // ==================== PART 2: SEND MESSAGE MENU OPTIONS ====================

    @Test
    void testSendMessageOptionDisregard() {
        String simulatedInput = "2\n";
        ByteArrayInputStream testInput = new ByteArrayInputStream(simulatedInput.getBytes());
        Message customMenuMessageSystem = new Message(5, new Scanner(testInput));

        String result = customMenuMessageSystem.sendMessage("+27718693002", "Discard text");
        assertEquals("Press 0 to delete the message.", result);
    }

    @Test
    void testSendMessageOptionStore() {
        String simulatedInput = "3\n";
        ByteArrayInputStream testInput = new ByteArrayInputStream(simulatedInput.getBytes());
        Message customMenuMessageSystem = new Message(5, new Scanner(testInput));

        String result = customMenuMessageSystem.sendMessage("+27718693002", "Store text");
        assertEquals("Message successfully stored.", result);
    }

    // ==================== PART 3: ARRAYS POPULATED BY PRELOAD ====================

    @Test
    void testSentArrayContainsExpectedMessages() {
        ArrayList<String> sent = (ArrayList<String>) message.getSentMessages();
        assertTrue(sent.contains("Did you get the cake?"));
        assertTrue(sent.contains("It is dinner time !"));
    }

    @Test
    void testStoredArrayContainsExpectedMessages() {
        ArrayList<String> stored = (ArrayList<String>) message.getStoredMessages();
        assertTrue(stored.contains("Where are you? You are late! I have asked you to be on time."));
        assertTrue(stored.contains("Ok, I am leaving without you."));
    }

    @Test
    void testDisregardedArrayContainsExpectedMessage() {
        // Explicit cast applied here to fix the Object compile error
        ArrayList<String> disregarded = (ArrayList<String>) message.getDisregardedMessages();
        assertTrue(disregarded.contains("Yohoooo, I am at your gate."));
    }

    // ==================== PART 3: LONGEST MESSAGE ====================

    @Test
    void testDisplayLongestMessage() {
        String longest = message.getLongestMessage();
        assertEquals("Where are you? You are late! I have asked you to be on time.", longest);
    }

    // ==================== PART 3: SEARCH BY RECIPIENT ====================

    @Test
    void testSearchByRecipientReturnsCorrectMessages() {
        ArrayList<String> results = message.getMessagesByRecipient("+27838884567");
        assertEquals(2, results.size());
        assertTrue(results.contains("Where are you? You are late! I have asked you to be on time."));
        assertTrue(results.contains("Ok, I am leaving without you."));
    }

    // ==================== PART 3: DELETE BY MESSAGE HASH ====================

    @Test
    void testDeleteByHashSuccessfully() {
        ArrayList<String> hashes = (ArrayList<String>) message.getStoredHashes();
        ArrayList<String> msgs = (ArrayList<String>) message.getStoredMessages();

        String targetMessage = "Where are you? You are late! I have asked you to be on time.";
        int idx = msgs.indexOf(targetMessage);
        assertTrue(idx >= 0, "Target pre-load message should exist");

        String targetHash = hashes.get(idx);
        String result = message.deleteByHash(targetHash);
        
        assertTrue(result.contains("successfully deleted"));
        assertFalse(((ArrayList<String>) message.getStoredMessages()).contains(targetMessage));
    }
}