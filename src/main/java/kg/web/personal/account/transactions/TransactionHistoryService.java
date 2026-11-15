package kg.web.personal.account.transactions;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

public class TransactionHistoryService {

    private final List<Transaction> transactions = new ArrayList<>();

    public void addTransaction(Transaction transaction) {
        transactions.add(Objects.requireNonNull(transaction));
    }

    public List<Transaction> getHistory(
            Long subscriberId,
            LocalDate startDate,
            LocalDate endDate
    ) {
        Objects.requireNonNull(subscriberId);
        Objects.requireNonNull(startDate);
        Objects.requireNonNull(endDate);

        if (startDate.isAfter(endDate)) {
            throw new IllegalArgumentException(
                    "Начальная дата не может быть позже конечной"
            );
        }

        return transactions.stream()
                .filter(t -> t.getSubscriberId().equals(subscriberId))
                .filter(t -> {
                    LocalDate date = t.getCreatedAt().toLocalDate();

                    return !date.isBefore(startDate)
                            && !date.isAfter(endDate);
                })
                .toList();
    }

    public List<Transaction> getExpenses(Long subscriberId) {
        return transactions.stream()
                .filter(t -> t.getSubscriberId().equals(subscriberId))
                .filter(t -> t.getType() == Transaction.Type.EXPENSE)
                .toList();
    }

    public List<Transaction> getDeposits(Long subscriberId) {
        return transactions.stream()
                .filter(t -> t.getSubscriberId().equals(subscriberId))
                .filter(t -> t.getType() == Transaction.Type.DEPOSIT)
                .toList();
    }
}