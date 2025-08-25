package G4_barcoEjerciciosExtras1;
// author @dannita

import java.time.LocalDate;

abstract class Barco {

    protected String matricula;
    protected int eslora;
    protected LocalDate anioDeFabricacion;

    public Barco(String aMatricula, int aEslora, LocalDate aAnioDeFabricacion) {
        matricula = aMatricula;
        eslora = aEslora;
        anioDeFabricacion = aAnioDeFabricacion;
    }

    public double moduloBase() {
        return eslora * 10;
    }

}
