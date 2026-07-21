package Strategy;

import intwerface.EstrategiaImposto;

public class ImpostoEUA implements EstrategiaImposto {
    @Override
    public double calcular(double valor) {
        return valor * 0.10; // 10% de imposto
    }
}
