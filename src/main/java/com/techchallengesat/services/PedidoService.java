package com.techchallengesat.services;

import com.techchallengesat.DTOS.PedidoDTO;
import com.techchallengesat.Models.Pedido;
import com.techchallengesat.Repositories.PedidoRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;

@Service
public class PedidoService {
    @Autowired
    private PedidoRepository pedidoRepository;

    @Autowired
    private NotificacaoService notificacaoService;

    @Transactional
    public Pedido criarPedido(PedidoDTO dto) {

        if (dto.getValor() <= 0) {
            throw new IllegalArgumentException("Valor inválido para o pedido.");
        }

        Pedido pedido = new Pedido();
        pedido.setClienteId(dto.getClienteId());
        pedido.setValor(dto.getValor());
        pedido.setDataCriacao(LocalDateTime.now());

        Pedido novoPedido = pedidoRepository.save(pedido);

        notificacaoService.enviarEmail(dto.getClienteId(), "Pedido criado com sucesso!");

        return novoPedido;
    }
}
