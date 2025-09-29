import java.util.Random;

public class Dado {
    private int numCaras;
    private  boolean trucado;
    private float peso;

    public Dado(int numCaras, boolean trucado, float peso) {
        this.numCaras = numCaras;
        this.trucado = trucado;
        this.peso = peso;
    }

    public int tirar(){
        return (int) (numCaras * Math.random()+1);
    }
}
