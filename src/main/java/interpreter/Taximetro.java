package interpreter;

public class Taximetro {

    public static String formula = "distancia * 3 + bandeirada";

    public static double calcularValor(double distancia, double bandeirada) {
        String expressao;

        expressao = formula.replace("distancia", Double.toString(distancia));
        expressao = expressao.replace("bandeirada", Double.toString(bandeirada));

        InterpretadorExpressao interpretador =
                new InterpretadorExpressoesAritmeticas(expressao);

        return interpretador.interpretar();
    }
}