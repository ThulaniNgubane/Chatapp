/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package thulani.chatapp;

import java.util.Random;
import javax.swing.JOptionPane;

/**
 *
 * @author Thulani Ngubane
 */
class Message {
    int totMessages = 0;
    Random random = new Random();
    int numMessages;

    public void sendMessages() {

        int numMesseges = Integer.parseInt(JOptionPane.showInputDialog("How many messages would you like to send?"));
        for (int i = 0; i < numMessages; i++) {

            String recipient = JOptionPane.showInputDialog("Enter recipient number (starting (+27)):");
            String message = JOptionPane.showInputDialog("Enter your message (maximum of 250 characters):");

            String messageStatus = checkMessageLength(message);
            JOptionPane.showMessageDialog(null, messageStatus);
            String messageID = generateMesssageID();
            String messageHash = createMessageHash(messageID, message, i + 1);

            String details = """
                    --- MessagesID---
                    1) MessagesHash 
                    2) Recipient 
                    3) Messages
                    """;
            JOptionPane.showMessageDialog(null, details);

            String[] options = {"Send Message", "Disregard Message"};
            int choice = JOptionPane.showOptionDialog(null, "Message Option", "Choose an Action", JOptionPane.DEFAULT_OPTION,JOptionPane.INFORMATION_MESSAGE, null ,options, options[0]);

            String result = sendMessageOption(choice, message, messageID, messageHash, recipient);
            JOptionPane.showMessageDialog(null, result);
            
            JOptionPane.showMessageDialog(null, "Total number of messages sent: " + totMessages);

            if (!checkRecipientCell(recipient)) {
                JOptionPane.showMessageDialog(null, "Cell Phone number is inccorect and does not contain the requid international code");
                continue;
            }
            if (messageStatus.startsWith("Messagae exceeded characters limit")) {
                continue;
            }
        }

    }

    public String checkMessageLength(String message) {

        if (message.length() > 250) {

            int excess = message.length() - 250;
            return "Message exceeds the limit of 250 characters" + excess + ", reduce  ";
        }
        return "message read to send.";
    }

    public boolean checkRecipientCell(String recipient) {
        return recipient.startsWith("+27") && recipient.length() <= 13;
    }

    public String createMessageHash(String messageID, String message, int count) {
        //messages splitted intp arrays of words
        String[] messagesArray = message.split("");
        int countLength = count + 1;
        String counting = String.valueOf(countLength);

        String a = messagesArray[0];
        String b = Character.toString(message.charAt(0));
        String c = Character.toString(message.charAt(1));
        String d = counting;
        String e = messagesArray[messagesArray.length - 1];
        return b + c + "," + d + a.toUpperCase() + e.toUpperCase();
    }

    public String generateMesssageID() {
        long id = 1000000000L + random.nextInt(90000000);   
        return String.valueOf(id);
                    
    }
    
    public String sendMessageOption(int choice, String message, String id, String hash, String recipient) {
        switch (choice) {
            case 0  -> {
                totMessages++;
                return "Message sent successfullty";
            }
            case 1 -> {
                return "To delete message press 0";
            }
            default -> {
                return "Option Invalid";
            }
                
        }
    }
}