/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package thulani.chatapp;

import javax.swing.JOptionPane;

/**
 *
 * @author Thulani Ngubane
 */
public class ChatApp {

    public static void main(String[] args) {
        Login objLogin = new Login();
        Message objMessage = new Message();

        String name = JOptionPane.showInputDialog("Enter name:");
        String surname = JOptionPane.showInputDialog("Enter surname:");
        String username = JOptionPane.showInputDialog("Enter your username(containg _ & ,5 chararacters):");
        String password = JOptionPane.showInputDialog("Enter your password:");
        String cellNumber = JOptionPane.showInputDialog("Enter cellphone number (starts with (+27))");

        if (objLogin.checkUsername(username) && objLogin.checkpasswordComplexity(password)) {
            JOptionPane.showMessageDialog(null, objLogin.registerUser(username, password, cellNumber));

            String newUsername = JOptionPane.showInputDialog("Enter username you have used to login with");
            String newPassword = JOptionPane.showInputDialog("Enter the password you have used to login with");
            boolean found = true;
            JOptionPane.showMessageDialog(null, objLogin.returnLoginStatus(found));

            // welcome message
            if (objLogin.loginUser(username, password)) {
                JOptionPane.showMessageDialog(null, "wellcom beck" + name + " " + "! LoggedIn Successfully");

                // (3 option) Loop untill user selects 'quit'
                 int option = 0;
                do {
                    String menu = """
                    --- QUICKCHAT MENU---
                    1) Send Messages
                    2) Show Recently Sent Messages
                    3) Quit
                    """;
                    ;

                    if (option == 1) {
                        objMessage.sendMessages();
                    } else if (option == 2) {
                        JOptionPane.showMessageDialog(null, "Coming soon...");
                    } else if (option == 3) {
                        JOptionPane.showMessageDialog(null, "Goodbye!");
                    } else {
                        JOptionPane.showMessageDialog(null, "Option Invalid");
                    }

                }  while (option != 3);
            } else {
                JOptionPane.showMessageDialog(null, "Login Failed!");
            }
        } else {
            JOptionPane.showMessageDialog(null, objLogin.registerUser(username, password, cellNumber));
                    
                    
                  
            }
        }
    
}
    

