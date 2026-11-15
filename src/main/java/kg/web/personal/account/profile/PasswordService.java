package kg.web.personal.account.profile;

import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;

public class PasswordService {

    private final BCryptPasswordEncoder passwordEncoder =
            new BCryptPasswordEncoder();

    public String hashPassword(String password) {

        if (password == null || password.length() < 8) {
            throw new IllegalArgumentException(
                    "Пароль должен содержать минимум 8 символов"
            );
        }

        return passwordEncoder.encode(password);
    }

    public boolean verifyPassword(
            String rawPassword,
            String hashedPassword
    ) {
        if (rawPassword == null || hashedPassword == null) {
            return false;
        }

        return passwordEncoder.matches(
                rawPassword,
                hashedPassword
        );
    }

    public String changePassword(
            String oldPassword,
            String newPassword,
            String currentPasswordHash
    ) {
        if (!verifyPassword(oldPassword, currentPasswordHash)) {
            throw new IllegalArgumentException(
                    "Неверный текущий пароль"
            );
        }

        return hashPassword(newPassword);
    }
}