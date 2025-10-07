package br.com.medtech.msagendamento.core.dtos;

import java.time.LocalDateTime;
import java.util.UUID;

public record NovaConsultaDTO(
        LocalDateTime dataHora,
        UUID medicoId,
        UUID pacienteId
    ) {
}
