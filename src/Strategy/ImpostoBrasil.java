package Strategy;

import intwerface.EstrategiaImposto;

public class ImpostoBrasil implements EstrategiaImposto {
    @Override
    public double calcular(double valor) {
        return valor * 0.15; // 15% de imposto
    }
}

