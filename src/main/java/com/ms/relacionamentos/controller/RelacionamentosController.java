package com.ms.relacionamentos.controller;

import com.ms.relacionamentos.dto.RelacionamentosRequestPayload;
import com.ms.relacionamentos.model.RelacionamentosModel;
import com.ms.relacionamentos.service.RelacionamentosService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/relacionamentos")
public class RelacionamentosController {

    @Autowired
    RelacionamentosService relacionamentosService;

    @PostMapping("/palavras/{idPalavra}/etiquetas/{idEtiqueta}")
    public ResponseEntity<?> relacionar(@RequestBody
                                        @Valid RelacionamentosRequestPayload payload){
        try {
            RelacionamentosModel novoRelacionamento = this.relacionamentosService.criarRelacionamento(payload);

            return ResponseEntity.status(HttpStatus.CREATED).body(novoRelacionamento);
        } catch (RuntimeException e) {
            return ResponseEntity.status(HttpStatus.CONFLICT).body(e.getMessage());
        }
    }

}
