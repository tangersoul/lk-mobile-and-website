package kg.web.personal.account.registration;

import java.util.regex.Pattern;

public class SubscriberRegistrationValidator {

    private static final Pattern EMAIL_PATTERN =
            Pattern.compile("^[A-Za-z0-9._%+-]+@[A-Za-z0-9.-]+\\.[A-Za-z]{2,}$");

    public boolean isValidEmail(String email) {
        return email != null
                && EMAIL_PATTERN.matcher(email).matches();
    }

    public boolean isValidPhone(String phone) {
        return phone != null
                && phone.matches("^\\+?[0-9]{10,15}$");
    }

    public boolean canRegister(String email, String phone) {
        return isValidEmail(email) && isValidPhone(phone);
    }
}