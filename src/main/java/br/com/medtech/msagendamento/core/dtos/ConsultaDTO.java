package br.com.medtech.msagendamento.core.dtos;

import br.com.medtech.msagendamento.core.domain.entities.StatusDaConsulta;
import com.fasterxml.jackson.annotation.JsonFormat;

import java.time.LocalDateTime;
import java.util.UUID;

public record ConsultaDTO(
        UUID id,
        LocalDateTime dataConsulta,
        StatusDaConsulta status,
        UUID medicoId,
        UUID pacienteId
    ) {
}
