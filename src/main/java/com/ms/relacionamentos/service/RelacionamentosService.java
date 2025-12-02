package com.ms.relacionamentos.service;

import com.ms.relacionamentos.client.EtiquetasClient;
import com.ms.relacionamentos.client.PalavrasClient;
import com.ms.relacionamentos.dto.RelacionamentosRequestPayload;
import com.ms.relacionamentos.model.RelacionamentosModel;
import com.ms.relacionamentos.repository.RelacionamentosRepository;
import feign.FeignException;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class RelacionamentosService {

    @Autowired
    RelacionamentosRepository relacionamentosRepository;

    @Autowired
    EtiquetasClient etiquetasClient;

    @Autowired
    PalavrasClient palavrasClient;

    public RelacionamentosModel criarRelacionamento(RelacionamentosRequestPayload payload){

        try{
            etiquetasClient.validarEtiqueta(payload.idEtiqueta());
        } catch (FeignException.NotFound e){
            throw new RuntimeException("Não existe etiqueta com este id");
        }

        try{
            palavrasClient.validarPalavra((payload.idPalavra()));
        } catch (FeignException.NotFound e){
            throw new RuntimeException("Não existe palavra com este Id");
        }

        RelacionamentosModel novoRelacionamento = new RelacionamentosModel();
        novoRelacionamento.setIdEtiqueta(payload.idEtiqueta());
        novoRelacionamento.setIdPalavra(payload.idPalavra());
        return this.relacionamentosRepository.save(novoRelacionamento);
    }
}
