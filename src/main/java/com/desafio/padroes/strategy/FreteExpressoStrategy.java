package com.desafio.padroes.strategy;

import org.springframework.stereotype.Component;

@Component
public class FreteExpressoStrategy implements FreteStrategy {

    @Override
    public String getModalidade() {
        return "EXPRESSO";
    }

    @Override
    public double calcular(double valorProdutos) {
        return valorProdutos * 0.15;
    }
}
