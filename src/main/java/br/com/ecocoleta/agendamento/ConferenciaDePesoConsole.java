package br.com.ecocoleta.agendamento;

import br.com.ecocoleta.comum.EntradaDePeso;
import java.math.BigDecimal;
import java.util.NoSuchElementException;
import java.util.Scanner;

public class ConferenciaDePesoConsole {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        try {
            System.out.print("Peso estimado (kg): ");
            BigDecimal estimadoKg = EntradaDePeso.converter(scanner.nextLine());

            System.out.print("Peso real (kg): ");
            BigDecimal pesoRealKg = EntradaDePeso.converter(scanner.nextLine());

            if (ConferenciaDePeso.foraDoEsperado(estimadoKg, pesoRealKg)) {
                System.out.println("Peso fora do esperado. Confira a pesagem.");
            } else {
                System.out.println("Peso dentro do esperado.");
            }
        } catch (IllegalArgumentException e) {
            System.out.println(e.getMessage());
        } catch (NoSuchElementException e) {
            System.out.println("Informe o peso.");
        }
    }
}
