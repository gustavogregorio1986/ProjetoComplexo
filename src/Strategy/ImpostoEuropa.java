package Strategy;

import intwerface.EstrategiaImposto;

public class ImpostoEuropa implements EstrategiaImposto {
    @Override
    public double calcular(double valor) {
        return valor * 0.20; // 20% de imposto
    }
}
