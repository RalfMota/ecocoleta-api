package br.com.ecocoleta.agendamento;

import java.math.BigDecimal;

public class ConferenciaDePeso {

    private static final BigDecimal TRES = new BigDecimal("3");

    public static boolean foraDoEsperado(BigDecimal estimadoKg, BigDecimal pesoRealKg) {
        if (estimadoKg == null || estimadoKg.compareTo(BigDecimal.ZERO) <= 0) {
            throw new IllegalArgumentException("O peso estimado deve ser maior que zero.");
        }
        if (pesoRealKg == null || pesoRealKg.compareTo(BigDecimal.ZERO) <= 0) {
            throw new IllegalArgumentException("O peso real deve ser maior que zero.");
        }
        boolean acimaDoTriplo = pesoRealKg.compareTo(estimadoKg.multiply(TRES)) > 0;
        boolean abaixoDeUmTerco = pesoRealKg.multiply(TRES).compareTo(estimadoKg) < 0;
        return acimaDoTriplo || abaixoDeUmTerco;
    }
}
