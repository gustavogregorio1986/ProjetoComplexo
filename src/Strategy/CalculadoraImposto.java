package Strategy;

import intwerface.EstrategiaImposto;

public class CalculadoraImposto {
    private EstrategiaImposto estrategia;

    public CalculadoraImposto(String pais) {
        this.estrategia = ImpostoFactory.getEstrategia(pais);
    }

    public double calcularImposto(double valor) {
        return estrategia.calcular(valor);
    }
}

