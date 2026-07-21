import Strategy.CalculadoraImposto;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        CalculadoraImposto calcBrasil = new CalculadoraImposto("Brasil");
        System.out.println("Imposto Brasil: " + calcBrasil.calcularImposto(1000));

        CalculadoraImposto calcEUA = new CalculadoraImposto("EUA");
        System.out.println("Imposto EUA: " + calcEUA.calcularImposto(1000));

        CalculadoraImposto calcEuropa = new CalculadoraImposto("Europa");
        System.out.println("Imposto Europa: " + calcEuropa.calcularImposto(1000));
    }
}