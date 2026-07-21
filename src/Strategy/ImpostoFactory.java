package Strategy;

import intwerface.EstrategiaImposto;

public class ImpostoFactory {
    public static EstrategiaImposto getEstrategia(String pais) {
        switch (pais.toLowerCase()) {
            case "brasil": return new ImpostoBrasil();
            case "eua": return new ImpostoEUA();
            case "europa": return new ImpostoEuropa();
            default: throw new IllegalArgumentException("País não suportado: " + pais);
        }
    }
}

