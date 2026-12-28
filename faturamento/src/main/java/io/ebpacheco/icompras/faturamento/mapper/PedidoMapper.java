package io.ebpacheco.icompras.faturamento.mapper;

import io.ebpacheco.icompras.faturamento.model.Cliente;
import io.ebpacheco.icompras.faturamento.model.ItemPedido;
import io.ebpacheco.icompras.faturamento.model.Pedido;
import io.ebpacheco.icompras.faturamento.subscribe.representation.DetalheItemPedidoRepresentation;
import io.ebpacheco.icompras.faturamento.subscribe.representation.DetalhePedidoRepresentation;
import org.springframework.stereotype.Component;

import java.util.List;

@Component
public class PedidoMapper {

    public Pedido map(DetalhePedidoRepresentation representation) {
        Cliente cliente = new Cliente(
                representation.nome(),
                representation.cpf(),
                representation.logradouro(),
                representation.numero(),
                representation.bairro(),
                representation.email(),
                representation.telefone()
        );

        List<ItemPedido> itens = representation.itens().stream().map(this::mapItem).toList();

        return new Pedido(representation.codigo(), cliente, representation.dataPedido(), representation.total(), itens);
    }

    private ItemPedido mapItem(DetalheItemPedidoRepresentation representation){
        return new ItemPedido(
                representation.codigoProduto(),
                representation.nome(),
                representation.valorUnitario(),
                representation.quantidade());
    }
}
