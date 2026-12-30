package mockitoTest;

import calculator.FineCalculator;
import interfacesEAbstracoes.example2.MultaIsenta;
import interfacesEAbstracoes.example2.PoliticaMulta;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.math.BigDecimal;
import java.time.LocalDate;

import static org.assertj.core.api.Assertions.assertThat;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.mockito.Mockito.*;

public class FineTest {

    PoliticaMulta politicaMulta = mock(PoliticaMulta.class);


    @Test
    @DisplayName("devolve exatamente o que a política responde para os dias contados")
    void shouldReturnPolicyResultForDaysLate() {
        // arrange: o mock responde 999.99 quando receber 10
        PoliticaMulta politica = mock(PoliticaMulta.class);
        when(politica.calcularMultaAtraso(10)).thenReturn(new BigDecimal("999.99"));
        FineCalculator calc = new FineCalculator(politica);

        // act: prazo 01/12, devolução 11/12 → 10 dias de atraso
        BigDecimal multa = calc.calculate(LocalDate.of(2026, 12, 1), LocalDate.of(2026, 12, 11));

        // assert
        assertThat(multa).isEqualByComparingTo("999.99");
        verify(politica).calcularMultaAtraso(10);
    }


    @Test
    @DisplayName("devolve null para 3 dias de atraso sem when")
    void shouldReturnNullIfNotWhen(){
        PoliticaMulta politica = mock(PoliticaMulta.class);
        BigDecimal result = politica.calcularMultaAtraso(3);
        assertThat(result).isNull();
    }


    @Test
    @DisplayName("retorno de acordo com politica")
    void shouldReturnPolicyFine(){

        PoliticaMulta politica = mock(PoliticaMulta.class);
        when(politica.calcularMultaAtraso(10)).thenReturn(new BigDecimal("100.99"));

        FineCalculator calculator = new FineCalculator(politica);
        BigDecimal f = calculator.calculate(LocalDate.of(2026, 12, 1), LocalDate.of(2026, 12, 11));

        assertThat(f).isEqualByComparingTo("100.99");
        verify(politica).calcularMultaAtraso(10);
    }


    @Test
    @DisplayName("deve retornar null para condição inválida")
    void shouldReturnNullIfNotConditionTrue(){

        PoliticaMulta politica = mock(PoliticaMulta.class);
        when(politica.calcularMultaAtraso(1)).thenReturn(new BigDecimal("91.19"));

        FineCalculator calculator = new FineCalculator(politica);
        BigDecimal f = calculator.calculate(LocalDate.of(2026, 12, 1), LocalDate.of(2026, 12, 3));

        assertThat(f).isNull();
        verify(politica).calcularMultaAtraso(2);
    }




}
