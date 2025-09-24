package com.techchallengesat.DTOS;

import java.io.Serializable;
import java.time.LocalDateTime;
import java.util.Objects;

public class PedidoDTO implements Serializable {
    private Long id;
    private Long clienteId;
    private Double valor;
    private LocalDateTime dataCriacao;

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public Long getClienteId() {
        return clienteId;
    }

    public void setClienteId(Long clienteId) {
        this.clienteId = clienteId;
    }

    public Double getValor() {
        return valor;
    }

    public void setValor(Double valor) {
        this.valor = valor;
    }

    public LocalDateTime getDataCriacao() {
        return dataCriacao;
    }

    public void setDataCriacao(LocalDateTime dataCriacao) {
        this.dataCriacao = dataCriacao;
    }

    @Override
    public boolean equals(Object o) {
        if (!(o instanceof PedidoDTO pedidoDTO)) return false;
        return Objects.equals(getId(), pedidoDTO.getId()) && Objects.equals(getClienteId(), pedidoDTO.getClienteId()) && Objects.equals(getValor(), pedidoDTO.getValor()) && Objects.equals(getDataCriacao(), pedidoDTO.getDataCriacao());
    }

    @Override
    public int hashCode() {
        return Objects.hash(getId(), getClienteId(), getValor(), getDataCriacao());
    }
}
