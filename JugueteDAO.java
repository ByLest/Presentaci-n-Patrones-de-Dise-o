import java.util.ArrayList;
import java.util.List;

public class JugueteDAO {

    private List<Juguete> lista = new ArrayList<>();

    public void guardar(Juguete j) {
        lista.add(j);
    }

    public List<Juguete> obtenerTodos() {
        return lista;
    }
}