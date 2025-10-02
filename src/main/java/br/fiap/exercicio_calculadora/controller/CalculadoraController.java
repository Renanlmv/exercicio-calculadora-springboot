package br.fiap.exercicio_calculadora.controller;

import br.fiap.exercicio_calculadora.service.CalculadoraService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;

import java.math.BigDecimal;
import java.util.Objects;

@Controller
public class CalculadoraController {
    private CalculadoraService service;

    public CalculadoraController(CalculadoraService service) {
        this.service = service;
    }

    @PostMapping("/calcular")
    public String calcular(@RequestParam double valor1,
                           @RequestParam double valor2,
                           @RequestParam String operacao,
                           Model model)
    {
        BigDecimal resultado = service.calcular(valor1, valor2, operacao);

        if (Objects.equals(operacao, "soma")) {
            double soma = valor1 + valor2;
            model.addAttribute("resultado", soma);

        } else if (Objects.equals(operacao, "subtracao")){
            double subtracao = valor1 - valor2;
            model.addAttribute("resultado", subtracao);

        } else if (Objects.equals(operacao, "multiplicacao")) {
            double multiplicacao = valor1 * valor2;
            model.addAttribute("resultado", multiplicacao);

        } else {
            double divisao = valor1 / valor2;
            model.addAttribute("resultado", divisao);
        }
        return "index";
    }

//    @PostMapping("/resposta")
//    public String subtrair(@RequestParam double a, @RequestParam double b, Model model) {
//        double subtracao = a - b;
//        model.addAttribute("resultadoSubtracao", subtracao);
//        return "index";
//    }

//    @PostMapping("/resposta")
//    public String multiplicar(@RequestParam double a, @RequestParam double b, Model model) {
//        double multiplicacao = a * b;
//        model.addAttribute("resultadoMultiplicacao", multiplicacao);
//        return "index";
//    }
//
//    @PostMapping("/resposta")
//    public String dividir(@RequestParam double a, @RequestParam double b, Model model) {
//        double divisao = a / b;
//        model.addAttribute("resultadoDivisao", divisao);
//        return "index";
//    }
}
