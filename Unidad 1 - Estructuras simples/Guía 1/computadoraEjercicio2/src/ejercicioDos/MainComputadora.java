package ejercicioDos;
// author @dannita

public class MainComputadora {

    public static void main(String[] args) {

        Computadora pc1 = new Computadora("Apple", "MacBook Air", "Apple M1 8-Core GPU", 8, 256, "macOS", "Gris espacial", 1.29, true, true);

        System.out.println("Marca: " + pc1.getMarca());
        System.out.println("Modelo: " + pc1.getModelo());
        System.out.println("Procesador: " + pc1.getProcesador());
        System.out.println("RAM: " + pc1.getRAM() + "gb");
        System.out.println("Almacenamiento: " + pc1.getAlmacenamiento() + "gb");
        System.out.println("Sistema Operativo: " + pc1.getSistemaOperativo());
        System.out.println("Color: " + pc1.getColor());
        System.out.println("Peso: " + pc1.getPeso() + "kg");
        System.out.println("Tiene teclado retro iluminado: " + (pc1.getTieneTecladoRetroIluminado() ? "Sí" : "No"));
        System.out.println("Es portatil: " + (pc1.getEsPortatil() ? "Sí" : "No"));
    }

}
