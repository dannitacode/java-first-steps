package mainPrincipalEjercicio7;
// author @dannita

class Main {

    public static void main(String[] args) {

        int[][] M = new int[10][10];
        int[][] P = new int[3][3];

        Interna.cargaGrande(M);
        Interna.muestraGrande(M);
        Interna.cargaPequeña(P);
        Interna.muestraPequeña(P);
        Interna.comprobacion(P, M);

    }
}
