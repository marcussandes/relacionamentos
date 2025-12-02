package com.ms.relacionamentos.model;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.UUID;

@Entity
@Table(name = "relacionamentos")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class RelacionamentosModel {

    @Id
    @GeneratedValue(strategy = GenerationType.AUTO)
    private UUID idRelacionamento;

    @Column(nullable = false)
    private Long idPalavra;

    public void setIdPalavra(Long idPalavra) {
        this.idPalavra = idPalavra;
    }

    @Column(nullable = false)
    private java.util.UUID idEtiqueta;

    public void setIdEtiqueta(java.util.UUID idEtiqueta) {
        this.idEtiqueta = idEtiqueta;

    }
}
