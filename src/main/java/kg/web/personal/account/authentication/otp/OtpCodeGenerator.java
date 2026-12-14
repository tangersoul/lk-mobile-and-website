package kg.web.personal.account.authentication.otp;

import java.security.SecureRandom;

public class OtpCodeGenerator {

    private static final SecureRandom RANDOM = new SecureRandom();

    public String generateCode() {
        int number = RANDOM.nextInt(1_000_000);
        return String.format("%06d", number);
    }
}