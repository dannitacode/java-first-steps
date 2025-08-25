package ejercicioUno;
// author @dannita

public class MainProducto {

    public static void main(String[] args) {

        Producto produ1 = new Producto(490201, "Puré de papas instantáneo", 1800, 6);

        System.out.println("Código: " + produ1.getCodigo());
        System.out.println("Producto: " + produ1.getDescripcion());
        System.out.println("Precio: $" + produ1.getPrecio());
        System.out.println("Stock: " + produ1.getStock());
    }

}
