package br.com.medtech.msagendamento.core.controllers;

import br.com.medtech.msagendamento.core.domain.usecases.CancelarConsultaUseCase;
import br.com.medtech.msagendamento.core.domain.usecases.NovaConsultaUseCase;
import br.com.medtech.msagendamento.core.dtos.ConsultaDTO;
import br.com.medtech.msagendamento.core.dtos.NovaConsultaDTO;
import br.com.medtech.msagendamento.core.gateways.ConsultaGatewayImpl;
import br.com.medtech.msagendamento.core.interfaces.DataSource;
import br.com.medtech.msagendamento.core.presenters.ConsultaPresenter;

public class ConsultaController {

    private final DataSource dataSource;

    public ConsultaController(DataSource dataSource) {
        this.dataSource = dataSource;
    }

    public static ConsultaController create(DataSource dataSource) {
        return new ConsultaController(dataSource);
    }

    public ConsultaDTO agendarConsulta(NovaConsultaDTO novaConsultaDTO) {
        var gateway = new ConsultaGatewayImpl(this.dataSource);
        var useCase = new NovaConsultaUseCase(gateway);
        var consulta = useCase.execute(novaConsultaDTO);

        return ConsultaPresenter.consultaParaDTO(consulta);
    }

    public ConsultaDTO cancelarConsulta(ConsultaDTO consultaDTO) {
        var gateway = new ConsultaGatewayImpl(this.dataSource);
        var useCase = new CancelarConsultaUseCase(gateway);
        var consulta = useCase.execute(consultaDTO);

        return ConsultaPresenter.consultaParaDTO(consulta);
    }
}
