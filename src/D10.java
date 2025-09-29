import java.util.List;

public class D10 extends Dado{
    private final static int D10_CARAS = 10;
    List<Integer> valor;
    public D10(boolean trucado, float peso, List<Integer> valor) {
        super(D10_CARAS, trucado, peso);
        this.valor = valor;
    }
}
