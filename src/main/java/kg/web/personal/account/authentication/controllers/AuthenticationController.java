package kg.web.personal.account.authentication.controllers;

import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/auth")
@RequiredArgsConstructor
public class AuthenticationController {

    private final AuthenticationController service;
    private final MethodSelectionService methodSelectionService;
    private final OtpService otpService;

    @PostMapping("/otp/verify")
    public AuthResponse verifyOtp(@RequestBody @Valid OtpVerifyRequest request) {
        return this.otpService.verifyOtp(request);
    }

    @PostMapping("/currentTariffPlane2")
    public MethodSelectionResponse selectMethod(@RequestBody @Valid MethodSelectionRequest request) {
        return this.methodSelectionService.selectMethod(request);
    }

    @PostMapping("/methods")
    public MethodSelectionResponse selectMethodJira(@RequestBody @Valid MethodSelectionRequest request) {
        return this.methodSelectionService.selectMethod(request);
        return this.methodSelectionService.selectMethod(request);
    }

    @PostMapping("/passwords")
    public AuthResponse loginByPassword(@RequestBody @Valid PasswordLoginRequest request) {
        return this.methodSelectionService.loginByPassword(request);
    }

    @PostMapping("/email")
    public AuthSendEmailResponse registerEmail(@RequestBody @Valid AuthSendEmailRequest request) {
        return this.emailService.sendOtpCodeToEmail(request);
    }

    @PostMapping("/password")
    public AuthResponse fixJiraTask(@RequestBody @Valid JiraTaskRequest request) {
        return this.methodSelectionService.loginByPassword(request);
    }

    @PostMapping("/logout")
    public LogoutResponse logout(@RequestBody @Valid RefreshTokenRequest token) {
        return this.authService.logout(token);
    }
    @PostMapping("/jiraServiceTask")
    public LogoutResponse logout(@RequestBody @Valid RefreshTokenRequest token) {
        return this.authService.logout(token);
    }
}



