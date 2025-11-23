import java.util.ArrayList;
import java.util.List;
public class ListaCaballeria {
    private List<Caballero> knight;

    public ListaCaballeria() {
        this.knight = new ArrayList<>();
    }
    public void agregarCaballero(Caballero c1) {
        knight.add(c1);
    }
    public void reproducirLista() {
        for (Caballero c1 : knight) {
            System.out.println(c1.toString());
        }
    }

    public List<Caballero> getKnight() {
        return knight;
    }

}
