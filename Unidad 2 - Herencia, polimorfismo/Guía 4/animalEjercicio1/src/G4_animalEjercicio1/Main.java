package G4_animalEjercicio1;
// author @dannita

public class Main {

    public static void main(String[] args) {

        Animal perro = new Perro("Docky", "Croquetas", 2, "Salchicha", "Perro");
        perro.metodoComer();
        Animal perro1 = new Perro("Felipe", "Croquetas", 5, "Poodle Toy", "Perro");
        perro1.metodoComer();

        Animal gato = new Gato("Memu", "Croquetas", 7, "Burmés", "Gato");
        gato.metodoComer();

        Animal caballo = new Caballo("Tuprack", "Avena", 12, "Árabe", "Caballo");
        caballo.metodoComer();
    }
}
