package kg.web.personal.account.transactions;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.Objects;

public class Transaction {

    public enum Type {
        EXPENSE,
        DEPOSIT
    }

    private final Long id;
    private final Long subscriberId;
    private final Type type;
    private final BigDecimal amount;
    private final LocalDateTime createdAt;
    private final String description;

    public Transaction(
            Long id,
            Long subscriberId,
            Type type,
            BigDecimal amount,
            LocalDateTime createdAt,
            String description
    ) {
        this.id = Objects.requireNonNull(id);
        this.subscriberId = Objects.requireNonNull(subscriberId);
        this.type = Objects.requireNonNull(type);
        this.amount = Objects.requireNonNull(amount);
        this.createdAt = Objects.requireNonNull(createdAt);
        this.description = Objects.requireNonNull(description);

        if (amount.signum() <= 0) {
            throw new IllegalArgumentException(
                    "Сумма операции должна быть положительной"
            );
        }
    }

    public Long getId() {
        return id;
    }

    public Long getSubscriberId() {
        return subscriberId;
    }

    public Type getType() {
        return type;
    }

    public BigDecimal getAmount() {
        return amount;
    }

    public LocalDateTime getCreatedAt() {
        return createdAt;
    }

    public String getDescription() {
        return description;
    }
}