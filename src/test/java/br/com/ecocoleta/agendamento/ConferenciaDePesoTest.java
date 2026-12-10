package br.com.ecocoleta.agendamento;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

import java.math.BigDecimal;
import org.junit.jupiter.api.Test;

class ConferenciaDePesoTest {

    private static final BigDecimal ESTIMADO = new BigDecimal("18");

    @Test
    void pesoDeExatamenteTresVezesOEstimadoEstaDentroDoEsperado() {
        assertThat(ConferenciaDePeso.foraDoEsperado(ESTIMADO, new BigDecimal("54"))).isFalse();
    }

    @Test
    void pesoAcimaDeTresVezesOEstimadoEstaForaDoEsperado() {
        assertThat(ConferenciaDePeso.foraDoEsperado(ESTIMADO, new BigDecimal("54.1"))).isTrue();
    }

    @Test
    void pesoDeExatamenteUmTercoDoEstimadoEstaDentroDoEsperado() {
        assertThat(ConferenciaDePeso.foraDoEsperado(ESTIMADO, new BigDecimal("6"))).isFalse();
    }

    @Test
    void pesoAbaixoDeUmTercoDoEstimadoEstaForaDoEsperado() {
        assertThat(ConferenciaDePeso.foraDoEsperado(ESTIMADO, new BigDecimal("5.9"))).isTrue();
    }

    @Test
    void pesoPoucoAbaixoDeUmTercoDeEstimadoNaoDivisivelPorTresEstaFora() {
        assertThat(ConferenciaDePeso.foraDoEsperado(new BigDecimal("10"), new BigDecimal("3.3"))).isTrue();
    }

    @Test
    void pesoPoucoAcimaDeUmTercoDeEstimadoNaoDivisivelPorTresEstaDentro() {
        assertThat(ConferenciaDePeso.foraDoEsperado(new BigDecimal("10"), new BigDecimal("3.4"))).isFalse();
    }

    @Test
    void naoDeveAceitarPesoZero() {
        assertThatThrownBy(() -> ConferenciaDePeso.foraDoEsperado(ESTIMADO, BigDecimal.ZERO))
                .isInstanceOf(IllegalArgumentException.class);
    }

    @Test
    void naoDeveAceitarPesoNegativo() {
        assertThatThrownBy(() -> ConferenciaDePeso.foraDoEsperado(ESTIMADO, new BigDecimal("-1")))
                .isInstanceOf(IllegalArgumentException.class);
    }

    @Test
    void naoDeveAceitarPesoNulo() {
        assertThatThrownBy(() -> ConferenciaDePeso.foraDoEsperado(ESTIMADO, null))
                .isInstanceOf(IllegalArgumentException.class);
    }

    @Test
    void naoDeveAceitarEstimadoNulo() {
        assertThatThrownBy(() -> ConferenciaDePeso.foraDoEsperado(null, new BigDecimal("10")))
                .isInstanceOf(IllegalArgumentException.class);
    }

    @Test
    void naoDeveAceitarEstimadoZero() {
        assertThatThrownBy(() -> ConferenciaDePeso.foraDoEsperado(BigDecimal.ZERO, new BigDecimal("10")))
                .isInstanceOf(IllegalArgumentException.class);
    }

    @Test
    void naoDeveAceitarEstimadoNegativo() {
        assertThatThrownBy(() -> ConferenciaDePeso.foraDoEsperado(new BigDecimal("-1"), new BigDecimal("10")))
                .isInstanceOf(IllegalArgumentException.class);
    }
}
