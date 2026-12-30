package calculator;

import interfacesEAbstracoes.example2.MultaEstudante;
import interfacesEAbstracoes.example2.MultaIsenta;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;

import java.math.BigDecimal;
import java.time.LocalDate;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

public class MultaIsentaTest {

    private final FineCalculator calculator = new FineCalculator(new MultaIsenta());


    @Test
    @DisplayName("devolução com data atrasada sempre gera multa de R$ 0.0")
    void shouldNotChargeFineForEveryDate() {

        BigDecimal fine = new MultaIsenta().calcularMultaAtraso(1460);
        assertThat(fine).isEqualByComparingTo("0");
    }

    @Test
    @DisplayName("Data nula gera exceção")
    void shouldThrowWhenDueDateIsNull() {
        LocalDate returnDate = LocalDate.of(2030, 12, 11);

        assertThatThrownBy(() -> calculator.calculate(null, returnDate))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessage("Datas não podem ser nulas");
    }

    @ParameterizedTest(name = "{0} dias de atraso gera multa = {1}")
    @CsvSource({
            "0, 0.0",
            "2, 0.0",
            "10, 0.0",
            "1000, 0.0",
            "111, 0.0"
    })
    void shouldChargeCorrectFineForDays(long dias, BigDecimal valorEsperado){
        BigDecimal fine = new MultaIsenta().calcularMultaAtraso(dias);
        assertThat(fine).isEqualByComparingTo(valorEsperado);
    }


}
