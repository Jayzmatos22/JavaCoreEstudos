package interfaces;

import java.time.LocalDate;

public class Livro extends ItemAcervo{

    public Livro(String titulo){
        super(titulo);
    }

    @Override
    public long prazoEmDias() {
        return 14;
    }

}
