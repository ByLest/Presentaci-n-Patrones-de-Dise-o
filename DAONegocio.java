public class DAONegocio{
    public static void main(String[] args) {

        JugueteDAO dao = new JugueteDAO();

        dao.guardar(new Juguete(1, "Carrito"));
        dao.guardar(new Juguete(2, "Muñeca"));

        for (Juguete j : dao.obtenerTodos()) {
            System.out.println(j.getId() + " - " + j.getNombre());
        }
    }
}