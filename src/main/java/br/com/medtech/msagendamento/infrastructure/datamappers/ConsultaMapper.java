package br.com.medtech.msagendamento.infrastructure.datamappers;

import br.com.medtech.msagendamento.core.dtos.ConsultaDTO;
import br.com.medtech.msagendamento.infrastructure.dtos.NotificacaoDTO;
import br.com.medtech.msagendamento.infrastructure.data.Consulta;

public final class ConsultaMapper {

    public static Consulta toEntity (ConsultaDTO consultaDTO) {
        return new Consulta(
                consultaDTO.id(),
                consultaDTO.dataConsulta(),
                consultaDTO.status(),
                consultaDTO.medicoId(),
                consultaDTO.pacienteId()
        );
    }

    public static NotificacaoDTO nototificacaoToConsultaDTO(ConsultaDTO consultaDTO) {
        return new NotificacaoDTO(
                consultaDTO.pacienteId(),
                consultaDTO.medicoId(),
                consultaDTO.dataConsulta(),
                consultaDTO.status()
        );
    }
}
