package kg.web.personal.account.authentication.otp;

import java.io.IOException;
import java.net.URI;
import java.net.URLEncoder;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;
import java.nio.charset.StandardCharsets;

public class TelegramOtpSender {

    private final HttpClient httpClient = HttpClient.newHttpClient();
    private final String botToken;

    public TelegramOtpSender(String botToken) {
        if (botToken == null || botToken.isBlank()) {
            throw new IllegalArgumentException("Telegram bot token is required");
        }
        this.botToken = botToken;
    }

    public boolean sendOtp(String chatId, String code)
            throws IOException, InterruptedException {

        String message = "Ваш код подтверждения: " + code;

        String body = "chat_id=" + encode(chatId)
                + "&text=" + encode(message);

        HttpRequest request = HttpRequest.newBuilder()
                .uri(URI.create(
                        "https://api.telegram.org/bot"
                                + botToken + "/sendMessage"))
                .header("Content-Type",
                        "application/x-www-form-urlencoded")
                .POST(HttpRequest.BodyPublishers.ofString(body))
                .build();

        HttpResponse<String> response = httpClient.send(
                request,
                HttpResponse.BodyHandlers.ofString()
        );

        return response.statusCode() == 200
                && response.body().contains("\"ok\":true");
    }

    private String encode(String value) {
        return URLEncoder.encode(value, StandardCharsets.UTF_8);
    }
}