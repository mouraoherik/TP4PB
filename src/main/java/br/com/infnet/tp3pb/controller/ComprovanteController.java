package br.com.infnet.tp3pb.controller;

import br.com.infnet.tp3pb.service.ComprovanteService;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;


@RestController
@RequestMapping("/comprovante")
public class ComprovanteController {
    private final ComprovanteService comprovanteService;


    public ComprovanteController(ComprovanteService comprovanteService) {
        this.comprovanteService = comprovanteService;
    }

    @GetMapping("/{id}")
    public String emitir(@PathVariable Long id){
        return comprovanteService.emitirComprovante(id);
    }
}
