package interfacesEAbstracoes.example1;

public class Dvd extends ItemAcervo {

    public Dvd(String titulo) {
        super(titulo);
    }

    @Override
    public long prazoEmDias() {
        return 3;
    }
}
