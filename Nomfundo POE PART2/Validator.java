public class Validator {

    public static boolean isValidPassword(String password) {
        return password.length() >= 8;
    }

    public static boolean isValidSAPhone(String phone) {
        return phone.length() == 10 && phone.startsWith("0");
    }
}
