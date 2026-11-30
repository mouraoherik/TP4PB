package br.com.infnet.tp3pb.service;

import br.com.infnet.tp3pb.model.Cliente;
import br.com.infnet.tp3pb.model.Instrumento;
import br.com.infnet.tp3pb.model.Pedido;
import org.springframework.stereotype.Service;


@Service
public class ComprovanteService {
    private final ClienteService clienteService;
    private final InstrumentoService instrumentoService;
    private final PedidoService pedidoService;

    public ComprovanteService(ClienteService clienteService, InstrumentoService instrumentoService, PedidoService pedidoService) {
        this.clienteService = clienteService;
        this.instrumentoService = instrumentoService;
        this.pedidoService = pedidoService;
    }

    public String emitirComprovante(long idPedido){
        Pedido pedido = pedidoService.buscarPorId(idPedido);
        Cliente cliente = clienteService.buscarPorId(pedido.getIdCliente());
        Instrumento instrumento = instrumentoService.buscarPorId(pedido.getIdCliente());

        return "Oficina de Luthieria\n" +
                "Pedido nº : " + pedido.getIdPedido() + "\n" +
                "Data de entrega : " + pedido.getDataEntrega() + "\n" +
                "Cliente: " + cliente.getNome() + " " + cliente.getTelefone() + "\n" +
                "Instrumento: " + instrumento.getTipoInstrumento() + " " + instrumento.getMarca() + " " + instrumento.getModelo() + "\n" +
                "Problema Relatado: " + pedido.getProblemaRelatado() + "\n" +
                "Valor: R$ " + pedido.getPreco().toString();
    }
}
