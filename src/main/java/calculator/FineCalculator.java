package calculator;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.temporal.ChronoUnit;

public class FineCalculator {

    private static final BigDecimal DAILY_FINE = new BigDecimal("0.50");

    public BigDecimal calculate(LocalDate dueDate, LocalDate returnDate) {
        if (dueDate == null || returnDate == null) {
            throw new IllegalArgumentException("Datas não podem ser nulas");
        }

        if (!returnDate.isAfter(dueDate)) {
            return BigDecimal.ZERO;
        }

        if (returnDate.isEqual(dueDate)) {
            return BigDecimal.ZERO;
        }

        long daysLate = ChronoUnit.DAYS.between(dueDate, returnDate);
        return DAILY_FINE.multiply(BigDecimal.valueOf(daysLate));
    }
}