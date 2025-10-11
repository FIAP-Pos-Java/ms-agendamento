package br.com.medtech.msagendamento.core.dtos;

import java.time.LocalDateTime;
import java.util.UUID;

public record NovaConsultaDTO(
        UUID consultaId,
        UUID medicoId,
        UUID pacienteId,
        LocalDateTime dataConsulta
    ) {
}
