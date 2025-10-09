package br.fiap.exercicio_calculadora.service;

import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.util.Objects;

@Service
public class CalculadoraService {
    public BigDecimal calcular(String valor1, String valor2, String operacao) {
        BigDecimal v1 = toBigDecimal(valor1);
        BigDecimal v2 = toBigDecimal(valor2);

        return switch(operacao) {
            case "soma" -> v1.add(v2);
            case "subtracao" -> v1.subtract(v2);
            case "multiplicacao" -> v1.multiply(v2);
            case "divisao" -> {
                if (v2.compareTo(BigDecimal.ZERO) == 0) {
                    throw new IllegalArgumentException("Não existe divisão por zero.");
                }
                // yield funciona como return
                yield v1.divide(v2, 6, RoundingMode.HALF_UP);
            }
            default -> throw new IllegalArgumentException("Operação inválida.");
        };
    }

    private BigDecimal toBigDecimal(String valor) {
        valor = valor.trim().replace(",", ".");
        try {
            return new BigDecimal(valor);
        } catch (Exception e) {
            throw new IllegalArgumentException("Você deve informar apenas números.");
        }
    }
}
