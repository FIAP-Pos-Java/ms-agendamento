package br.com.medtech.msagendamento.core.presenters;

import br.com.medtech.msagendamento.core.domain.entities.Consulta;
import br.com.medtech.msagendamento.core.dtos.ConsultaDTO;
import br.com.medtech.msagendamento.core.dtos.NovaConsultaDTO;

public final class ConsultaPresenter {

    public static NovaConsultaDTO novaConsultaParaDTO(Consulta consulta) {
        return new NovaConsultaDTO(
            consulta.getId(),
            consulta.getMedicoId(),
            consulta.getPacienteId(),
            consulta.getDataHora()
        );
    }

    public static ConsultaDTO consultaParaDTO(Consulta consulta) {
        return new ConsultaDTO(
            consulta.getId(),
            consulta.getDataHora(),
            consulta.getStatus(),
            consulta.getMedicoId(),
            consulta.getPacienteId()
        );
    }
}
