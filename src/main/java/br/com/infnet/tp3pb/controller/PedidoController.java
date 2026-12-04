package br.com.infnet.tp3pb.controller;


import br.com.infnet.tp3pb.model.ErrorResponse;
import br.com.infnet.tp3pb.model.Pedido;
import br.com.infnet.tp3pb.model.StatusPedido;
import br.com.infnet.tp3pb.service.PedidoService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDate;
import java.util.List;
import java.util.NoSuchElementException;

@RestController
@RequestMapping("/pedidos")
public class PedidoController {
    private final PedidoService pedidoService;

    public PedidoController(PedidoService pedidoService) {
        this.pedidoService = pedidoService;
    }

    @GetMapping("{id}")
    public ResponseEntity buscarPorId(@PathVariable Long id){
        Pedido pedido = pedidoService.buscarPorId(id);

        if (pedido != null) {
            return ResponseEntity.ok().body(pedido);
        }
        else{
            return ResponseEntity.notFound().build();
        }
    }

    @GetMapping
    public List<Pedido> listarPedidos(){
        return pedidoService.listarPedidos();
    }

    @PostMapping
    public ResponseEntity salvar(@Valid @RequestBody Pedido pedido){
        Pedido criado = pedidoService.cadastrarPedido(pedido.getIdCliente(),
                pedido.getIdInstrumento(),pedido.getDataEntrada(),
                pedido.getProblemaRelatado(),pedido.getPreco());

        return ResponseEntity.status(HttpStatus.CREATED).body(criado);
    }

    @PutMapping("{id}")
    public ResponseEntity atualizar(@PathVariable Long id,@Valid @RequestBody Pedido entrada){

        pedidoService.atualizar(id,entrada.getIdCliente(),
                entrada.getIdInstrumento(),entrada.getDataEntrada(),
                entrada.getDataEntrega(),entrada.getProblemaRelatado(),
                entrada.getPreco(),entrada.getStatusPedido());

        return ResponseEntity.ok().body(entrada);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity deletar(@PathVariable Long id){
        pedidoService.remover(id);
        return ResponseEntity.noContent().build();
    }

    @PutMapping("{id}/atualizarStatus")
    public ResponseEntity atualizarStatus(@PathVariable Long id, @Valid @RequestBody StatusPedido status){
        Pedido atualizado = pedidoService.atualizarStatus(id,status);

        return ResponseEntity.ok().body(atualizado);
    }

    @PutMapping("{id}/atualizarDataEntrega")
    public ResponseEntity atualizarDataEntrega(@PathVariable Long id, @Valid @RequestBody LocalDate data){
        Pedido atualizado = pedidoService.atualizarDataEntrega(id,data);

        return ResponseEntity.ok().body(atualizado);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity deletar(@PathVariable Long id){
        pedidoService.remover(id);
        return ResponseEntity.noContent().build();
    }

    @ExceptionHandler(NoSuchElementException.class)
    public ResponseEntity<ErrorResponse> pedidoNaoEncontrado(NoSuchElementException exception) {
        return ResponseEntity.status(HttpStatus.NOT_FOUND)
                .body(new ErrorResponse(exception.getMessage()));
    }

    @ExceptionHandler(IllegalArgumentException.class)
    public ResponseEntity<ErrorResponse> campoIncorreto(IllegalArgumentException exception) {
        return ResponseEntity.status(HttpStatus.NOT_FOUND)
                .body(new ErrorResponse(exception.getMessage()));
    }
}
