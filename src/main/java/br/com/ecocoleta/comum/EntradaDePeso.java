package br.com.ecocoleta.comum;

import java.math.BigDecimal;

public class EntradaDePeso {

    public static BigDecimal converter(String texto) {
        if (texto == null || texto.isBlank()) {
            throw new IllegalArgumentException("Informe o peso.");
        }
        try {
            return new BigDecimal(texto.strip().replace(',', '.'));
        } catch (NumberFormatException e) {
            throw new IllegalArgumentException(
                    "Peso inválido: \"" + texto + "\". Digite um número, como 17,5.", e);
        }
    }
}
