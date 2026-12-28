package interfaces;

import java.time.LocalDate;

public class Dvd extends ItemAcervo {

    public Dvd(String titulo) {
        super(titulo);
    }

    @Override
    public long prazoEmDias() {
        return 3;
    }
}
