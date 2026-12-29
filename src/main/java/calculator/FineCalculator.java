package calculator;

import interfacesEAbstracoes.example2.PoliticaMulta;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.temporal.ChronoUnit;

public class FineCalculator  {

    private final PoliticaMulta politicaMulta;

    public FineCalculator(PoliticaMulta politicaMulta) {
        if (politicaMulta == null) {
            throw new IllegalArgumentException("Política de multa não pode ser nula");
        }
        this.politicaMulta = politicaMulta;
    }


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
        return politicaMulta.calcularMultaAtraso(daysLate);
    }
}