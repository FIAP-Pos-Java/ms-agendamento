package br.com.medtech.msagendamento.core.dtos;

import br.com.medtech.msagendamento.core.domain.entities.StatusDaConsulta;

import java.time.LocalDateTime;
import java.util.UUID;

public record ConsultaDTO(
        UUID id,
        LocalDateTime dataHora,
        StatusDaConsulta status,
        UUID medicoId,
        UUID pacienteId
    ) {
}
