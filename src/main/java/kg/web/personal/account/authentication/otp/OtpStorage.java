package kg.web.personal.account.authentication.otp;

import java.time.Instant;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

public class OtpStorage {

    private final Map<String, OtpData> codes = new ConcurrentHashMap<>();

    public void save(String userId, String code, Instant expiresAt) {
        codes.put(userId, new OtpData(code, expiresAt));
    }

    public boolean verify(String userId, String enteredCode) {
        OtpData data = codes.get(userId);

        if (data == null) {
            return false;
        }

        OtpCodeValidator validator = new OtpCodeValidator();

        boolean valid = validator.validate(
                enteredCode,
                data.code(),
                data.expiresAt()
        );

        if (valid) {
            codes.remove(userId, data);
        }

        return valid;
    }

    private record OtpData(String code, Instant expiresAt) {
    }
}