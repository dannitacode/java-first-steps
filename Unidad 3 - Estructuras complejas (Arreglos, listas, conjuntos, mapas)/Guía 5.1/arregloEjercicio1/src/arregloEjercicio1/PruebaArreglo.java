package arregloEjercicio1;
// author @dannita

class PruebaArreglo {

    public static void main(String[] args) {

        int[] vectorSuma = {13, 16, 19, 22, 25, 28};
        String arregloVocales = ("Supercalifragilisticoespialidoso");
        String arregloCaracter = ("(b,*),(c,*),(d,*)");
        char caracter = ('*');

        int[][] matrizMayor = {
            {4},
            {8, 10},
            {2, 12, 5}
        };

        Arreglo.sumarLista(vectorSuma);
        Arreglo.buscarMayor(matrizMayor);
        Arreglo.cuentaVocales(arregloVocales);
        Arreglo.cuentaCaracter(arregloCaracter, caracter);

    }
}
