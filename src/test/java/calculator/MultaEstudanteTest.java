package calculator;

import interfacesEAbstracoes.example2.MultaEstudante;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;

import java.math.BigDecimal;
import java.time.LocalDate;

import static org.assertj.core.api.Assertions.assertThat;

public class MultaEstudanteTest {

    private final FineCalculator calculator = new FineCalculator(new MultaEstudante());


    @Test
    @DisplayName("estudante - devolução 1 dia após o prazo gera multa de R$ 0.25")
    void shouldChargeFineForOneDay() {
        LocalDate dueDate = LocalDate.of(2026, 12, 30);
        LocalDate returnDate = LocalDate.of(2026, 12, 31);

        BigDecimal fine = calculator.calculate(dueDate, returnDate);

        assertThat(fine).isEqualByComparingTo("0.25");
    }

    @Test
    @DisplayName("estudante - não deve gerar multa com retorno no mesmo dia")
    void shouldNotChargeFineWhenReturnDateIsEqualDue() {
        LocalDate dueDate = LocalDate.of(2026, 12, 30);
        LocalDate returnDate = LocalDate.of(2026, 12, 30);

        BigDecimal fine = calculator.calculate(dueDate, returnDate);

        assertThat(fine).isEqualByComparingTo("0.0");
    }

    // a multa é calculada apenas com os dias de atraso
    @Test
    @DisplayName("estudante - 4 dia de atraso gera multa 1.0")
    void shouldChargeFineFor4DelayDay() {

        BigDecimal fine = new MultaEstudante().calcularMultaAtraso(4);

        assertThat(fine).isEqualByComparingTo("1.0");
    }

    @Test
    @DisplayName("estudante - 100 dias de atraso gera multa 25.0")
    void shouldChargeFineFor100DelayDays() {

        BigDecimal fine = new MultaEstudante().calcularMultaAtraso(100);

        assertThat(fine).isEqualByComparingTo("25.0");
    }


    @ParameterizedTest(name = "{0} dias de atraso gera multa = {1}")
    @CsvSource({
        "0, 0.00",
        "2, 0.50",
        "10, 2.50",
        "1000, 250.00",
        "111, 27.75"
    })
    void shouldChargeCorrectFineForDays(long dias, BigDecimal valorEsperado){
        BigDecimal fine = new MultaEstudante().calcularMultaAtraso(dias);
        assertThat(fine).isEqualByComparingTo(valorEsperado);
    }



}
