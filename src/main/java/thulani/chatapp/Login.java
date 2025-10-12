/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package thulani.chatapp;

/**
 *
 * @author Thulani Ngubane
 */
class Login {
    private String username;
    private String password;
    private String cellPhoneNumber;

    private String storedUsername;
    private String storedPassword;
    private String storedCellNumber;

    public boolean checkUsername(String username) {
        boolean hasLength = username.length() >= 5;
        boolean Contains = username.contains("_");

        if (hasLength && Contains) {
            return true;
        } else {
            return false;
        }
    }

    public boolean checkpasswordComplexity(String password) {
        boolean hasLength = password.length() >= 8;
        boolean hasUppercase = password.matches(".*[A-Z].*");
        boolean hasNumbers = password.matches(".*[0-9].*");
        boolean hasSpecialCharacter = password.chars().anyMatch(c -> Character.isLetter(c));

        if (hasLength && hasUppercase && hasNumbers && hasSpecialCharacter) {
            return true;
        } else {
            return false;
        }
    }

    public boolean checkcellPhoneNumber(String cellPhoneNumber) {

        return (cellPhoneNumber.length() == 12 && cellPhoneNumber.startsWith("+27"));

    }

    public String registerUser(String username, String password, String cellPhonenumber) {
        boolean correctUsername = checkUsername(username);
        boolean correctPassword = checkpasswordComplexity(password);
        boolean correctNumber = checkcellPhoneNumber(cellPhonenumber);

        if (!checkUsername(username)) {
            return "Username entered is incorrecly formatted. Please ensure that your username contains (_) and is no more than 5 characters.";
        }
        if (!checkpasswordComplexity(password)) {
            return "Password entered is incorectly formated. Please ensure that your password has atleast 8 characters, it has capital letter, contains a number and a number.";
        }
        if (!checkcellPhoneNumber(cellPhonenumber)) {
            return "CellPhone Number is not incorrectly formated or does not contaiin international code of (+27), correct your number and try agin.";

        }
        // if all condition are met, stored and success message. 
        this.storedUsername = username;
        this.storedPassword = password;
        this.storedCellNumber = cellPhonenumber;
        return "Username captured successfully " + "n Password captured successfully" + "n Cell phone number captured successfully.";
    }

    public boolean loginUser(String username, String password) {
        return username.equals(this.storedUsername) && username.equals(this.storedPassword);
    }

    public String returnLoginStatus(boolean Loggedin) {
        if (Loggedin) {
            return "Login Succesfull";
        } else {
            return "Login Unsuccessfull. Incorrect Username or Password";
        }

    }

}
    
