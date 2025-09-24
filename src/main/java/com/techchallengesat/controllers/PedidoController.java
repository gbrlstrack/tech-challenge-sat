package com.techchallengesat.controllers;

import com.techchallengesat.DTOS.PedidoDTO;
import com.techchallengesat.services.PedidoService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/pedidos")
public class PedidoController {
    @Autowired
    private PedidoService pedidoService;

    @PostMapping
    public ResponseEntity<String> criarPedido(@RequestBody PedidoDTO dto) {
        try {
            pedidoService.criarPedido(dto);
            return ResponseEntity.ok("Pedido criado com sucesso.");

        } catch (IllegalArgumentException e) {
            return ResponseEntity.badRequest().body(e.getMessage());
        } catch (Exception e) {
            return ResponseEntity.internalServerError().body("Ocorreu um erro interno ao criar o pedido.");
        }
    }
}