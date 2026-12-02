package com.desafio.padroes.strategy;

import org.springframework.stereotype.Component;

@Component
public class FreteRetiradaStrategy implements FreteStrategy {

    @Override
    public String getModalidade() {
        return "RETIRADA";
    }

    @Override
    public double calcular(double valorProdutos) {
        return 0.0;
    }
}
