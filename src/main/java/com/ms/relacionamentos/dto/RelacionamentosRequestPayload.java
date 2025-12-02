package com.ms.relacionamentos.dto;

import java.util.UUID;

public record RelacionamentosRequestPayload(
        Long idPalavra,

        Long idEtiqeuta
) {
    public UUID idEtiqueta() {
        return null;
    }
}
