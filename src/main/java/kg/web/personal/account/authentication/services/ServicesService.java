package kg.web.personal.account.authentication.services;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.List;

public class ServicesService {
    public TransactionsResponse getTransactions(LocalDate startDate, LocalDate endDate, String language) {
        String ban = getCurrentUserBan();
        TransactionsDatesRequest datesRequest = buildDatesRequest(startDate, endDate);


        log.info("Calling billing: ban={}, period=[{}, {}]",
                ban, datesRequest.startDate(), datesRequest.endDate());

        BillingTransactionsResponse billingResponse = billingClient.getTransactions(ban, datesRequest, language);

        log.info("Billing response received: totalElements={}",
                billingResponse.totalElements());

        List<TransactionItemResponse> items = mapContent(billingResponse.content());
        TransactionsSummary summary = calculateSummary(items);

        return new TransactionsResponse(
                items,
                billingResponse.totalElements(),
                billingResponse.totalPages(),
                billingResponse.number(),
                billingResponse.size(),
                billingResponse.first(),
                billingResponse.last(),
                summary.totalExpenses(),
                summary.totalReplenishments(),
                summary.balanceChange()
        );
    }
    private record TransactionsSummary(
            BigDecimal totalExpenses,
            BigDecimal totalReplenishments,
            BigDecimal balanceChange
    ) {

    }

    private TransactionItemResponse toResponse(SubscriberTransactions transaction) {
        return new TransactionItemResponse(
                transaction.id(),
                transaction.title(),
                transaction.description(),
                normalizeType(transaction.type()),
                MoneyUtils.toSom(transaction.amount()),
                transaction.createDateTime()
        );
    }
}
