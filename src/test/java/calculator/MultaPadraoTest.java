package calculator;

import interfacesEAbstracoes.example2.MultaPadrao;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;

import java.math.BigDecimal;

import static org.assertj.core.api.Assertions.assertThat;

public class MultaPadraoTest {

    @ParameterizedTest(name = "{0} dias de atraso gera multa = {1}")
    @CsvSource({
            "0, 0.0",
            "2, 1.0",
            "10, 5.0",
            "1000, 500.0",
            "10000, 5000.0"
    })
    void shouldChargeCorrectFineForDays(long dias, BigDecimal valorEsperado){
        BigDecimal fine = new MultaPadrao().calcularMultaAtraso(dias);
        assertThat(fine).isEqualByComparingTo(valorEsperado);
    }
}
