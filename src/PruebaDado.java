import java.util.ArrayList;
import java.util.List;

public class PruebaDado {

    public static void main(String[] arg){
        List<Integer> valores = new ArrayList<>(List.of(0,10,20,30,40,50,60,70,80,90));
        D10 dado10 = new D10(false,1000,valores);


        System.out.println(dado10.tirar());

    }
}
