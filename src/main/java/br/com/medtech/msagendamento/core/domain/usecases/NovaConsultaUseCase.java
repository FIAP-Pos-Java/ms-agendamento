package br.com.medtech.msagendamento.core.domain.usecases;

import br.com.medtech.msagendamento.core.domain.entities.Consulta;
import br.com.medtech.msagendamento.core.domain.entities.StatusDaConsulta;
import br.com.medtech.msagendamento.core.dtos.ConsultaDTO;
import br.com.medtech.msagendamento.core.dtos.NovaConsultaDTO;
import br.com.medtech.msagendamento.core.gateways.ConsultaGateway;
import br.com.medtech.msagendamento.core.presenters.ConsultaPresenter;
import br.com.medtech.msagendamento.core.util.Generator;

public class NovaConsultaUseCase {

    private final ConsultaGateway consultaGateway;

    public NovaConsultaUseCase(ConsultaGateway consultaGateway) {
        this.consultaGateway = consultaGateway;
    }

    public Consulta execute(NovaConsultaDTO novaConsultaDTO) {
        Consulta novaConsulta = criarNovaConsulta(novaConsultaDTO);
        ConsultaDTO consultaDTO = ConsultaPresenter.consultaParaDTO(novaConsulta);
        this.consultaGateway.agendarConsulta(consultaDTO);
        return novaConsulta;
    }

    private Consulta criarNovaConsulta(NovaConsultaDTO dto) {
        return new Consulta(Generator.generateId(), dto.dataConsulta(), StatusDaConsulta.AGENDADA, dto.medicoId(), dto.pacienteId());
    }
}
