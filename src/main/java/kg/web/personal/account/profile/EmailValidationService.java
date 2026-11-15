package kg.web.personal.account.profile;

import java.util.regex.Pattern;

public class EmailValidationService {

    private static final Pattern EMAIL_PATTERN =
            Pattern.compile(
                    "^[A-Za-z0-9._%+-]+@[A-Za-z0-9.-]+\\.[A-Za-z]{2,}$"
            );

    public boolean isValidEmail(String email) {
        return email != null
                && EMAIL_PATTERN.matcher(email).matches();
    }

    public String normalizeEmail(String email) {
        if (email == null) {
            throw new IllegalArgumentException(
                    "Email не может быть пустым"
            );
        }

        String normalized = email.trim().toLowerCase(
                java.util.Locale.ROOT
        );

        if (!isValidEmail(normalized)) {
            throw new IllegalArgumentException(
                    "Некорректный формат Email"
            );
        }

        return normalized;
    }

    public boolean isEmailChanged(
            String currentEmail,
            String newEmail
    ) {
        String normalizedNewEmail = normalizeEmail(newEmail);

        if (currentEmail == null) {
            return true;
        }

        return !currentEmail.trim().equalsIgnoreCase(
                normalizedNewEmail
        );
    }
}