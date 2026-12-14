package kg.web.personal.account.transactions;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.List;
import java.util.Objects;

public class WeeklyExpenseService {

    private final TransactionHistoryService historyService;

    public WeeklyExpenseService(TransactionHistoryService historyService) {
        this.historyService = Objects.requireNonNull(historyService);
    }

    public BigDecimal calculateWeeklyExpenses(Long subscriberId) {

        LocalDate today = LocalDate.now();
        LocalDate startDate = today.minusDays(6);

        List<Transaction> transactions =
                historyService.getHistory(
                        subscriberId,
                        startDate,
                        today
                );

        return transactions.stream()
                .filter(t -> t.getType() == Transaction.Type.EXPENSE)
                .map(Transaction::getAmount)
                .reduce(BigDecimal.ZERO, BigDecimal::add);
    }
}