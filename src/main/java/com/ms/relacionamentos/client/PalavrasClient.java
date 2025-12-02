package com.ms.relacionamentos.client;

import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;

@FeignClient(name = "palavras-client", url = "http://localhost:8082")
public interface PalavrasClient {

    @GetMapping("palavras/existe/{idPalavra}")
    void validarPalavra(@PathVariable("idPalavra") Long idPalavra);
}

