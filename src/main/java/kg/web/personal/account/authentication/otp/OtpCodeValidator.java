package kg.web.personal.account.authentication.otp;

import java.time.Instant;
import java.util.Objects;

public class OtpCodeValidator {

    public boolean validate(
            String enteredCode,
            String expectedCode,
            Instant expiresAt
    ) {
        if (enteredCode == null || expectedCode == null || expiresAt == null) {
            return false;
        }

        if (enteredCode.length() != 6 || !enteredCode.matches("\\d{6}")) {
            return false;
        }

        if (!Instant.now().isBefore(expiresAt)) {
            return false;
        }

        return Objects.equals(enteredCode, expectedCode);
    }
}