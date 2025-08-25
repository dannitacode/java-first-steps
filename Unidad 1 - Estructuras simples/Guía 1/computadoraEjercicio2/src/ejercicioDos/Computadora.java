package ejercicioDos;
// author @dannita

public class Computadora {

    private String marca;
    private String modelo;
    private String procesador;
    private int RAM;
    private int almacenamiento;
    private String sistemaOperativo;
    private String color;
    private double peso;
    private boolean tieneTecladoRetroIluminado;
    private boolean esPortatil;

    public Computadora(String marca, String modelo, String procesador, int RAM, int almacenamiento, String sistemaOperativo, String color, double peso, boolean tieneTecladoRetroIluminado, boolean esPortatil) {
        this.marca = marca;
        this.modelo = modelo;
        this.procesador = procesador;
        this.RAM = RAM;
        this.almacenamiento = almacenamiento;
        this.sistemaOperativo = sistemaOperativo;
        this.color = color;
        this.peso = peso;
        this.tieneTecladoRetroIluminado = tieneTecladoRetroIluminado;
        this.esPortatil = esPortatil;
    }

    public void setMarca(String marca) {
        this.marca = marca;
    }

    public void setModelo(String modelo) {
        this.modelo = modelo;
    }

    public void setProcesador(String procesador) {
        this.procesador = procesador;
    }

    public void setRAM(int RAM) {
        this.RAM = RAM;
    }

    public void setAlmacenamiento(int almacenamiento) {
        this.almacenamiento = almacenamiento;
    }

    public void setSistemaOperativo(String sistemaOperativo) {
        this.sistemaOperativo = sistemaOperativo;
    }

    public void setColor(String color) {
        this.color = color;
    }

    public void setPeso(double peso) {
        this.peso = peso;
    }

    public void setTieneTecladoIluminado(boolean tieneTecladoRetroIluminado) {
        this.tieneTecladoRetroIluminado = tieneTecladoRetroIluminado;
    }

    public void setEsPortatil(boolean esPortatil) {
        this.esPortatil = esPortatil;
    }

    public String getMarca() {
        return marca;
    }

    public String getModelo() {
        return modelo;
    }

    public String getProcesador() {
        return procesador;
    }

    public int getRAM() {
        return RAM;
    }

    public int getAlmacenamiento() {
        return almacenamiento;
    }

    public String getSistemaOperativo() {
        return sistemaOperativo;
    }

    public String getColor() {
        return color;
    }

    public double getPeso() {
        return peso;
    }

    public boolean getTieneTecladoRetroIluminado() {
        return tieneTecladoRetroIluminado;
    }

    public boolean getEsPortatil() {
        return esPortatil;
    }

}
