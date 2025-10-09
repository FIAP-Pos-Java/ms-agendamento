package br.com.medtech.msagendamento.infrastructure.datamappers;

import br.com.medtech.msagendamento.core.dtos.ConsultaDTO;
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
}
