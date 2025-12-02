package com.ms.relacionamentos.client;

import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;

import java.util.UUID;

@FeignClient(name = "etiquetas-client", url = "http://localhost:8080")
public interface EtiquetasClient {

    @GetMapping("etiquetas/existe/{idEtiqueta}")
    void validarEtiqueta(@PathVariable("idEtiqueta")UUID idEtiqueta);
}
