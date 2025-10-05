package string_and_dates;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;

public record Transaction (String description, double amount,
                           OperationType type, LocalDate date) {
    private static DateTimeFormatter DATE_FORMATTER = DateTimeFormatter.ofPattern("dd.MM.yyyy");

    public static Transaction fromString(String input) {
        String[] parts = input.split(";");

        String desc = parts[0].trim();
        double amt = Double.parseDouble(parts[1].trim());

        OperationType opType = OperationType.valueOf(parts[2].trim().toUpperCase());

        LocalDate date = LocalDate.parse(parts[3].trim(), DATE_FORMATTER);

        return new Transaction(desc, amt, opType,date);
    }
    @Override
    public String toString() {
        return String.format("%-25s | %10.2f | %-7s | %s", description,amount,type,date.format(DATE_FORMATTER));
    }
}
