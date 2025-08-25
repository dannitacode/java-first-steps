package G4_electrodomesticoEjercicio2;
// author @dannita

public class Electrodomestico {

    protected double precio;
    protected String color;
    protected char consumoEnergetico;
    protected double peso;

    public Electrodomestico() {
    }

    public Electrodomestico(double precio, String color, char consumo, double peso) {
        this.precio = precio;
        this.color = color;
        consumoEnergetico = consumo;
        this.peso = peso;
        comprobarColor(color);
        comprobarConsumoEnergetico(consumoEnergetico);
    }

    public double getPrecio() {
        return precio;
    }

    public String getColor() {
        return comprobarColor(color);
    }

    public char getConsumoEnergetico() {
        return comprobarConsumoEnergetico(consumoEnergetico);
    }

    public double getPeso() {
        return peso;
    }

    public void setPrecio(double precio) {
        this.precio = precio;
    }

    public void setColor(String color) {
        this.color = color;
    }

    public void setConsumoEnergetico(char consumoEnergetico) {
        this.consumoEnergetico = consumoEnergetico;
    }

    public void setPeso(double peso) {
        this.peso = peso;
    }

    private char comprobarConsumoEnergetico(char consumoEnergetico) {
        String ltr = String.valueOf(consumoEnergetico).toUpperCase();

        if (ltr.charAt(0) == 'A' || ltr.charAt(0) == 'B' || ltr.charAt(0) == 'C' || ltr.charAt(0) == 'D' || ltr.charAt(0) == 'E' || ltr.charAt(0) == 'F') {
            return ltr.charAt(0);
        } else {
            return 'F';
        }
    }

    private String comprobarColor(String color) {
        if (color.equalsIgnoreCase("Blanco") || color.equalsIgnoreCase("Negro") || color.equalsIgnoreCase("Rojo") || color.equalsIgnoreCase("Azul") || color.equalsIgnoreCase("Gris")) {
            return color;
        } else {
            return "Blanco";
        }
    }

    public double precioFinal() {
        switch (consumoEnergetico) {
            case 'A':
                if (peso >= 1 && peso <= 19) {
                    return precio = 1100;
                } else if (peso >= 20 && peso <= 49) {
                    return precio = 1500;
                } else if (peso >= 50 && peso <= 79) {
                    return precio = 1800;
                } else if (peso >= 80) {
                    return precio = 2000;
                }

            case 'B':
                if (peso >= 1 && peso <= 19) {
                    return precio = 900;
                } else if (peso >= 20 && peso <= 49) {
                    return precio = 1300;
                } else if (peso >= 50 && peso <= 79) {
                    return precio = 1400;
                } else if (peso >= 80) {
                    return precio = 1800;
                }

            case 'C':
                if (peso >= 1 && peso <= 19) {
                    return precio = 700;
                } else if (peso >= 20 && peso <= 49) {
                    return precio = 1100;
                } else if (peso >= 50 && peso <= 79) {
                    return precio = 1400;
                } else if (peso >= 80) {
                    return precio = 1600;
                }

            case 'D':
                if (peso >= 1 && peso <= 19) {
                    return precio = 600;
                } else if (peso >= 20 && peso <= 49) {
                    return precio = 1000;
                } else if (peso >= 50 && peso <= 79) {
                    return precio = 1300;
                } else if (peso >= 80) {
                    return precio = 1500;
                }

            case 'E':
                if (peso >= 1 && peso <= 19) {
                    return precio = 400;
                } else if (peso >= 20 && peso <= 49) {
                    return precio = 800;
                } else if (peso >= 50 && peso <= 79) {
                    return precio = 1100;
                } else if (peso >= 80) {
                    return precio = 1300;
                }

            case 'F':
                if (peso >= 1 && peso <= 19) {
                    return precio = 200;
                } else if (peso >= 20 && peso <= 49) {
                    return precio = 600;
                } else if (peso >= 50 && peso <= 79) {
                    return precio = 900;
                } else if (peso >= 80) {
                    return precio = 1100;
                }
        }
        return precio;
    }

}
