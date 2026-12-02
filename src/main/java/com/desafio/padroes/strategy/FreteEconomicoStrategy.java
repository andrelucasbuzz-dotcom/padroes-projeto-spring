package com.desafio.padroes.strategy;

import org.springframework.stereotype.Component;

@Component
public class FreteEconomicoStrategy implements FreteStrategy {

    @Override
    public String getModalidade() {
        return "ECONOMICO";
    }

    @Override
    public double calcular(double valorProdutos) {
        return valorProdutos * 0.05;
    }
}
