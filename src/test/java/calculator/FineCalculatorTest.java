package calculator;

import interfacesEAbstracoes.example2.MultaEstudante;
import interfacesEAbstracoes.example2.MultaPadrao;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;


import java.math.BigDecimal;
import java.time.LocalDate;

import static org.assertj.core.api.Assertions.assertThatThrownBy;
import static org.assertj.core.api.Assertions.assertThat;

class FineCalculatorTest {

    private final FineCalculator calculator = new FineCalculator(new MultaPadrao());
    FineCalculator calc = new FineCalculator(dias -> BigDecimal.valueOf(dias));



    // FINANCE TESTS
    @Test
    @DisplayName("devolução três dias após o prazo gera multa de R$ 1.50")
    void shouldChargeFineForEachDayLate() {
        // arrange
        LocalDate dueDate = LocalDate.of(2026, 10, 15);
        LocalDate returnDate = LocalDate.of(2026, 10, 18);

        // act
        BigDecimal fine = calculator.calculate(dueDate, returnDate);

        // assert
        assertThat(fine).isEqualByComparingTo("1.50");
    }

    @Test
    @DisplayName("devolução 1 dia após o prazo gera multa de R$ 0,50")
    void shouldChargeFineForOneDayLate() {
        // arrange
        LocalDate dueDate = LocalDate.of(2026, 10, 15);
        LocalDate returnDate = LocalDate.of(2026, 10, 16);

        // act
        BigDecimal fine = calculator.calculate(dueDate, returnDate);

        // assert
        assertThat(fine).isEqualByComparingTo("0.50");
    }

    @Test
    @DisplayName("data de devolução nula lança exceção")
    void shouldThrowWhenReturnDateIsNull() {
        LocalDate dueDate = LocalDate.of(2026, 10, 15);
        assertThatThrownBy(() -> calculator.calculate(dueDate, null))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessage("Datas não podem ser nulas");
    }

    @Test
    @DisplayName("devolução no mesmo dia gera multa de R$ 0.0")
    void shouldNotChargeFineWhenReturnedOnDueDate() {
        LocalDate dueDate = LocalDate.of(2026, 12, 12);
        LocalDate returnDate = LocalDate.of(2026, 12, 12);

        BigDecimal fine = calculator.calculate(dueDate, returnDate);

        assertThat(fine).isEqualByComparingTo("0");
    }

    @Test
    @DisplayName("devolução antes do prazo gera multa R$ 0.0")
    void shouldNotChargeFineWhenReturnedIsBeforeDue() {
        LocalDate dueDate = LocalDate.of(2026, 12, 12);
        LocalDate returnDate = LocalDate.of(2026, 12, 11);

        BigDecimal fine = calculator.calculate(dueDate, returnDate);

        assertThat(fine).isEqualByComparingTo("0.0");
    }


    @Test
    @DisplayName("data de prazo nula lança exceção")
    void shouldThrowWhenDueIsNull() {
        LocalDate returnDate = LocalDate.of(2026, 12, 11);

        assertThatThrownBy(() -> calculator.calculate(null, returnDate))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessage("Datas não podem ser nulas");
    }


    @Test
    @DisplayName("devolução antes do prazo gera multa de R$ 0.0")
    void shouldNotChargeFineWhenReturnedBeforeDue() {
        LocalDate dueDate = LocalDate.of(2026, 12, 12);
        LocalDate returnDate = LocalDate.of(2026, 12, 11);

        BigDecimal fine = calculator.calculate(dueDate, returnDate);

        assertThat(fine).isEqualByComparingTo("0");
    }

    @Test
    @DisplayName("deve devolver data de atraso correta")
    void shouldReturnCorrectDateDelay() {
        LocalDate due = LocalDate.of(2026, 11, 28);
        LocalDate returnDate = LocalDate.of(2026, 12, 3);
        BigDecimal d = calc.calculate(due, returnDate);
        assertThat(d).isEqualByComparingTo("5");
    }

    @Test
    @DisplayName("deve lançar exceção em data nula")
    void shouldThrowWhenPolicyIsNull() {
        LocalDate due = LocalDate.of(2026, 11, 28);
        LocalDate returnDate = LocalDate.of(2026, 12, 3);
       /* BigDecimal d = nn.calculate(due, returnDate);*/
        assertThatThrownBy(() -> new FineCalculator(null))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessage("Política de multa não pode ser nula");
    }


    @ParameterizedTest(name = "Contagem: empréstimo {0} - devolução {1} - atraso {2}")
    @CsvSource({
            "2028-01-03, 2028-02-01, 29",
            "2026-12-30, 2027-01-11, 12",
            "2027-02-10, 2027-02-21, 11",
            "2029-12-20, 2030-01-10, 21",
            "2026-10-20, 2027-01-11, 83",
            "2028-02-28, 2028-03-01, 2",
            "2027-02-28, 2027-03-01, 1",
    })
    void shouldCountCorrectIntervalDates(LocalDate dueDate, LocalDate returnDate, BigDecimal diasEsperado) {
        BigDecimal  d = calc.calculate(dueDate, returnDate);
        assertThat(d).isEqualByComparingTo(diasEsperado);
    }
}
