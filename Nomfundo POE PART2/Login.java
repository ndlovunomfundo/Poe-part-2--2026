import java.util.regex.Pattern;

public class Login {

    private String registeredUsername;
    private String registeredPassword;
    private String registeredPhone;
    private String firstName;
    private String lastName;

    public boolean checkUserName(String username) {
        return username.contains("_") && username.length() <= 5;
    }

    public boolean checkPasswordComplexity(String password) {
        Pattern capitalLetter = Pattern.compile("[A-Z]");
        Pattern number        = Pattern.compile("[0-9]");
        Pattern specialChar   = Pattern.compile("[!@#$%^&*(),.?\":{}|<>]");

        return password.length() >= 8 &&
               capitalLetter.matcher(password).find() &&
               number.matcher(password).find() &&
               specialChar.matcher(password).find();
    }

    public boolean checkCellphoneNumber(String phone) {
        return Pattern.matches("\\+27[0-9]{9}", phone);
    }

    public String registerUser(String username, String password,
                               String phone, String firstName, String lastName) {
        if (!checkUserName(username)) {
            return "Username is not correctly formatted; please ensure that your " +
                   "username contains an underscore and is no more than five characters in length.";
        }
        if (!checkPasswordComplexity(password)) {
            return "Password is not correctly formatted; please ensure that the password " +
                   "contains at least eight characters, a capital letter, a number, and a special character.";
        }
        if (!checkCellphoneNumber(phone)) {
            return "Cell phone number is incorrectly formatted or does not contain an " +
                   "international code. Please correct the number and try again.";
        }

        this.registeredUsername = username;
        this.registeredPassword = password;
        this.registeredPhone    = phone;
        this.firstName          = firstName;
        this.lastName           = lastName;

        return "Registration successful! Welcome " + firstName + " " + lastName + ".";
    }

    public boolean loginUser(String username, String password) {
        return username.equals(registeredUsername) &&
               password.equals(registeredPassword);
    }

    public String returnLoginStatus(String username, String password) {
        if (loginUser(username, password)) {
            return "Welcome back " + firstName + " " + lastName + "! It is great to see you again.";
        } else {
            return "Username or password incorrect, please try again.";
        }
    }

    public String getRegisteredUsername() { return registeredUsername; }
    public String getRegisteredPhone()    { return registeredPhone; }
    public String getFirstName()          { return firstName; }
    public String getLastName()           { return lastName; }
}
