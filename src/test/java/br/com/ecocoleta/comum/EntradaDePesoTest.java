package br.com.ecocoleta.comum;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

import java.math.BigDecimal;
import org.junit.jupiter.api.Test;

class EntradaDePesoTest {

    @Test
    void deveConverterPesoComVirgula() {
        assertThat(EntradaDePeso.converter("17,5")).isEqualByComparingTo(new BigDecimal("17.5"));
    }

    @Test
    void deveConverterPesoComPonto() {
        assertThat(EntradaDePeso.converter("17.5")).isEqualByComparingTo(new BigDecimal("17.5"));
    }

    @Test
    void deveIgnorarEspacosNasPontas() {
        assertThat(EntradaDePeso.converter(" 18 ")).isEqualByComparingTo(new BigDecimal("18"));
    }

    @Test
    void naoDeveAceitarTextoQueNaoENumero() {
        assertThatThrownBy(() -> EntradaDePeso.converter("abc"))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessage("Peso inválido: \"abc\". Digite um número, como 17,5.");
    }

    @Test
    void naoDeveAceitarTextoVazio() {
        assertThatThrownBy(() -> EntradaDePeso.converter(""))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessage("Informe o peso.");
    }

    @Test
    void naoDeveAceitarTextoNulo() {
        assertThatThrownBy(() -> EntradaDePeso.converter(null))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessage("Informe o peso.");
    }
}
