package com.desafio.padroes.service;

import com.desafio.padroes.client.ViaCepClient;
import com.desafio.padroes.model.Endereco;
import com.desafio.padroes.model.Pedido;
import com.desafio.padroes.model.PedidoRepository;
import com.desafio.padroes.strategy.FreteStrategy;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Map;
import java.util.function.Function;
import java.util.stream.Collectors;

@Service
public class PedidoService {

    private final PedidoRepository pedidoRepository;
    private final ViaCepClient viaCepClient;
    private final Map<String, FreteStrategy> estrategiasFrete;

    public PedidoService(PedidoRepository pedidoRepository,
                         ViaCepClient viaCepClient,
                         List<FreteStrategy> strategies) {
        this.pedidoRepository = pedidoRepository;
        this.viaCepClient = viaCepClient;
        this.estrategiasFrete = strategies.stream()
                .collect(Collectors.toMap(
                        s -> s.getModalidade().toUpperCase(),
                        Function.identity()
                ));
    }

    public List<Pedido> listarTodos() {
        return pedidoRepository.findAll();
    }

    public Pedido criarPedido(Pedido pedido) {
        String modalidade = pedido.getModalidadeFrete() != null
                ? pedido.getModalidadeFrete().toUpperCase()
                : "ECONOMICO";

        FreteStrategy strategy = estrategiasFrete.get(modalidade);
        if (strategy == null) {
            throw new IllegalArgumentException("Modalidade de frete inválida: " + modalidade);
        }

        if (pedido.getEnderecoEntrega() != null && pedido.getEnderecoEntrega().getCep() != null) {
            String cep = pedido.getEnderecoEntrega().getCep().replaceAll("\\D", "");
            Endereco enderecoCompleto = viaCepClient.consultarCep(cep);
            pedido.setEnderecoEntrega(enderecoCompleto);
        }

        double frete = strategy.calcular(pedido.getValorProdutos());
        pedido.setModalidadeFrete(modalidade);
        pedido.setValorFrete(frete);
        pedido.setValorTotal(pedido.getValorProdutos() + frete);

        return pedidoRepository.save(pedido);
    }

    public void deletarPedido(Long id) {
        pedidoRepository.deleteById(id);
    }
}
