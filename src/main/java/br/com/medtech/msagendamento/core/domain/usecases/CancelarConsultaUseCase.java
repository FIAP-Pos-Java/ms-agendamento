package br.com.medtech.msagendamento.core.domain.usecases;

import br.com.medtech.msagendamento.core.domain.entities.Consulta;
import br.com.medtech.msagendamento.core.domain.entities.StatusDaConsulta;
import br.com.medtech.msagendamento.core.dtos.ConsultaDTO;
import br.com.medtech.msagendamento.core.gateways.ConsultaGateway;
import br.com.medtech.msagendamento.core.presenters.ConsultaPresenter;

public class CancelarConsultaUseCase {

    private final ConsultaGateway consultaGateway;

    public CancelarConsultaUseCase(ConsultaGateway consultaGateway) {
        this.consultaGateway = consultaGateway;
    }

    public Consulta execute(ConsultaDTO consultaDTO) {
        Consulta consulta = criarConsultaCancelada(consultaDTO);
        ConsultaDTO consultaCanceladaDTO = ConsultaPresenter.consultaParaDTO(consulta);
        this.consultaGateway.cancelarConsulta(consultaCanceladaDTO.id());
        return consulta;
    }

    private Consulta criarConsultaCancelada(ConsultaDTO dto) {
        return new Consulta(dto.id(), dto.dataConsulta(), StatusDaConsulta.CANCELADA, dto.medicoId(), dto.pacienteId());
    }
}
