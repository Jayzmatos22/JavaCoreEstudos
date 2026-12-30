package interfacesEAbstracoes.example1;

public class Revista extends ItemAcervo {

    public Revista(String titulo){
        super(titulo);
    }

    @Override
    public long prazoEmDias() {
        return 7;
    }
}
