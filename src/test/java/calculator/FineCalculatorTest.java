package calculator;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.math.BigDecimal;
import java.time.LocalDate;

import static org.assertj.core.api.Assertions.assertThatThrownBy;
import static org.assertj.core.api.Assertions.assertThat;

class FineCalculatorTest {

    private final FineCalculator calculator = new FineCalculator();

    @Test
    @DisplayName("devolução três dias após o prazo gera multa de R$ 1,50")
    void shouldChargeFineForEachDayLate(){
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
    void shouldChargeFineForOneDayLate(){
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
    void shouldThrowWhenReturnDateIsNull(){
        LocalDate dueDate = LocalDate.of(2026, 10, 15);
        assertThatThrownBy(() -> calculator.calculate(dueDate, null))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessage("Datas não podem ser nulas");
    }

    @Test
    @DisplayName("devolução no mesmo dia gera multa de R$ 0.0")
    void shouldNotChargeFineWhenReturnedOnDueDate(){
        LocalDate dueDate = LocalDate.of(2026, 12, 12);
        LocalDate returnDate = LocalDate.of(2026, 12, 12);

        BigDecimal fine = calculator.calculate(dueDate, returnDate);

        assertThat(fine).isEqualByComparingTo("0");
    }

    @Test
    @DisplayName("devolução antes do prazo gera multa R$ 0.0")
    void shouldNotChargeFineWhenReturnedIsBeforeDue(){
        LocalDate dueDate = LocalDate.of(2026, 12, 12);
        LocalDate returnDate = LocalDate.of(2026, 12, 11);

        BigDecimal fine = calculator.calculate(dueDate, returnDate);

        assertThat(fine).isEqualByComparingTo("0.0");
    }


    @Test
    @DisplayName("data de prazo nula lança exceção")
    void shouldThrowWhenDueIsNull(){
        LocalDate returnDate = LocalDate.of(2026, 12, 11);

        assertThatThrownBy(() -> calculator.calculate(null, returnDate))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessage("Datas não podem ser nulas");
    }


    @Test
    @DisplayName("devolução antes do prazo gera multa de R$ 0.0")
    void shouldNotChargeFineWhenReturnedBeforeDue(){
        LocalDate dueDate = LocalDate.of(2026, 12, 12);
        LocalDate returnDate = LocalDate.of(2026, 12, 11);

        BigDecimal fine = calculator.calculate(dueDate, returnDate);

        assertThat(fine).isEqualByComparingTo("0");
    }






}
