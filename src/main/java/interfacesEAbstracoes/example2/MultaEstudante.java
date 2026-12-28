package interfacesEAbstracoes.example2;

import java.math.BigDecimal;

public class MultaEstudante implements PoliticaMulta{
    private BigDecimal FINE = new BigDecimal("0.75");


    public BigDecimal calcularMultaAtraso(long diasAtraso){
        return FINE.multiply(BigDecimal.valueOf(diasAtraso));
    }
}
