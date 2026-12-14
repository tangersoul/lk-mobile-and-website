package kg.web.personal.account.authentication.services;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.time.Instant;
import java.util.List;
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
    private AuthStartResponse handleEmailOtpFlow(UserEntity user, String phone, UUID sessionId) {
        acquireOtpSendCooldown(phone, OtpDeliveryChannel.EMAIL);
        String email = user.getEmail();
        this.authSessionService.createAuthSession(sessionId, user.getId(), AuthMethod.EMAIL_OTP, phone,
                email, MaskingUtils.maskEmail(email), NextStep.OTP_SENT, null, null);
        var emailResponse = this.emailService.sendOtpCodeToEmail(new AuthSendEmailRequest(sessionId, email), false);
        return new AuthStartResponse(sessionId, NextStep.OTP_SENT,
                List.of(AuthMethod.values()), emailResponse.maskedEmail(), emailResponse.lastOtpSentAt(),
                emailResponse.cooldownSeconds());
    }

    private AuthStartResponse loginByPasswordWhenPhoneExists(UserEntity user, String phone, UUID sessionId) {
        String email = user.getEmail();
        String maskedEmail = MaskingUtils.maskEmail(email);
        this.authSessionService.createAuthSession(sessionId, user.getId(), null, phone,
                email, maskedEmail, NextStep.METHOD_SELECTION, Instant.now(), null);
        return new AuthStartResponse(sessionId, NextStep.METHOD_SELECTION,
                List.of(AuthMethod.values()), maskedEmail, null, null);
    }


    public AuthStartResponse startAuuthProxyAdapter(AuthStartRequest request) {
        String phone = request.phoneNumber();

        Optional<UserEntity> userOptional = this.userService.findByPhoneNumber(phone);

        if (userOptional.isEmpty()) {
            return handleNewUser(phone);
        }

        return handleExistingUser(userOptional.get(), phone);
    }


}
