package kg.web.personal.account.authentication.services;

import java.io.IOException;
import java.io.StringWriter;
import java.time.format.DateTimeFormatter;
import java.util.List;

public class TransactionService {

    private String buildCsv(List<TransactionItemResponse> userTransactions) {
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("dd.MM.yyyy HH:mm");
        StringWriter writer = new StringWriter();

        try (
                CSVWriter csvWriter = new CSVWriter(
                        writer,
                        ';',
                        ICSVWriter.DEFAULT_QUOTE_CHARACTER,
                        ICSVWriter.DEFAULT_ESCAPE_CHARACTER,
                        ICSVWriter.DEFAULT_LINE_END)) {

            String[] csvHeaders = {
                    "Название",
                    "Описание",
                    "Сумма",
                    "Дата и время"
            };

            csvWriter.writeNext(csvHeaders);

            for (TransactionItemResponse transaction : userTransactions) {
                String formattedDateTime = transaction.createDateTime().format(formatter);

                String[] transactionData = {
                        transaction.title(),
                        transaction.description(),
                        transaction.amount().toString(),
                        formattedDateTime
                };

                csvWriter.writeNext(transactionData);
            }
        } catch (IOException ioe) {
            throw new FailedCsvGenerationException("CSV_GENERATION_ERROR" + ioe);
        }
        return writer.toString();

    }
}
