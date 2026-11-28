package interpreter;

public class Corrida {

    private double distancia;
    private double bandeirada;

    public double getDistancia() {
        return distancia;
    }

    public void setDistancia(double distancia) {
        this.distancia = distancia;
    }

    public double getBandeirada() {
        return bandeirada;
    }

    public void setBandeirada(double bandeirada) {
        this.bandeirada = bandeirada;
    }

    public double calcularValor() {
        return Taximetro.calcularValor(this.distancia, this.bandeirada);
    }
}