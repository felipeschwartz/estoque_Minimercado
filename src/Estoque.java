import java.util.ArrayList;

public class Estoque {
    public static ArrayList<Produtos> produto = new ArrayList<>();

    public static boolean insereProduto(Produtos p) {
        produto.add(p);
        return true;
    }
}
