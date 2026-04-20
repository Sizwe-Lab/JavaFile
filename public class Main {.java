public static void main(String[] args) {

    Login user = new Login();

    // This is where I register the user
    String message = user.registerUser("kyl_1", "Ch&&sec@ke99!", "+27838968976");
    System.out.println(message);

    // Test login
    boolean login = user.loginUser("kyl_1", "Ch&&sec@ke99!");

    // This is where I return my login status
    System.out.println(user.returnLoginStatus(login, "Kyle", "Smith"));
}
public class Login {

    public boolean checkUserName(String username) {
        return username.contains("_") && username.length() <= 5;
    }

}public boolean checkPasswordComplexity(String password) {
    return password.matches("^(?=.*[A-Z])(?=.*\\d)(?=.*[@#$%^&+=!]).{8,}$");
}
System.out.println(user.checkPasswordComplexity("Ch&&sec@ke99!")); // true
System.out.println(user.checkPasswordComplexity("password")); // false

//This method is where I check the cell phone number format
public boolean checkCellPhoneNumber(String phone) {
    return phone.matches("^\\+\\d{1,3}\\d{7,10}$");
}
System.out.println(user.checkCellPhoneNumber("+27838968976")); // true
System.out.println(user.checkCellPhoneNumber("08966553")); // false
public String registerUser(String username, String password, String phone) {

    if (!checkUserName(username)) {
        return "Username is not correctly formatted; please ensure that your username contains an underscore and is no more than five characters in length.";
    }

    if (!checkPasswordComplexity(password)) {
        return "Password is not correctly formatted; please ensure that the password contains at least eight characters, a capital letter, a number, and a special character.";
    }

    if (!checkCellPhoneNumber(phone)) {
        return "Cell phone number incorrectly formatted or does not contain international code.";
    }

    return "User registered successfully.";
}
System.out.println(user.registerUser("kyl_1", "Ch&&sec@ke99!", "+27838968976"));
public class Login {
    private String storedUsername;
private String storedPassword;

storedUsername = username;
storedPassword = password;

return "User registered successfully.";
public boolean loginUser(String username, String password) {
    return username.equals(storedUsername) && password.equals(storedPassword);
}
// This is where I register the user
user.registerUser("kyl_1", "Ch&&sec@ke99!", "+27838968976");

// Now I'm testing login
System.out.println(user.loginUser("kyl_1", "Ch&&sec@ke99!")); // true
System.out.println(user.loginUser("kyl_1", "wrongpass")); // false
public String returnLoginStatus(boolean loginSuccess, String firstName, String lastName) {

    if (loginSuccess) {
        return "Welcome " + firstName + ", " + lastName + " it is great to see you again.";
    } else {
        return "Username or password incorrect, please try again.";
    }
}