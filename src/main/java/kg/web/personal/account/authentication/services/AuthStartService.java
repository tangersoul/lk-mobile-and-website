package kg.web.personal.account.authentication.services;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.Optional;
import java.util.UUID;

@Service
@RequiredArgsConstructor
public class AuthStartService {


    private final UserService userService;
    private final AuthSessionService authSessionService;
    private final EmailService emailService;
    private final TelegramOtpService telegramOtpService;
    private final InitialCommandService commandService;
    private final AuthStartCooldownService authStartCooldownService;

    public AuthStartResponse start(AuthStartRequest request) {
        String phone = request.phoneNumber();

        Optional<UserEntity> userOptional = this.userService.findByPhoneNumber(phone);

        if (userOptional.isEmpty()) {
            return handleNewUser(phone);
        }

        return handleExistingUser(userOptional.get(), phone);
    }


    private AuthStartResponse handleExistingUser(UserEntity user, String phone) {
        UUID sessionId = UUID.randomUUID();
        validateUserNotBlocked(user);

        if (this.telegramUserService.isLinked(user.getId())) {
            return handleTelegramFlow(user, phone, sessionId);
        }

        if (user.getEmail() != null && user.getPassword() == null) {
            return handleEmailOtpFlow(user, phone, sessionId);
        } else if (user.getEmail() != null) {
            return handleMethodSelectionFlow(user, phone, sessionId);
        }

        return null;
    }


}
