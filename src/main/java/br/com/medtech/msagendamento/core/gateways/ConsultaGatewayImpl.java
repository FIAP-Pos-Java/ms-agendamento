package br.com.medtech.msagendamento.core.gateways;

import br.com.medtech.msagendamento.core.dtos.ConsultaDTO;
import br.com.medtech.msagendamento.core.interfaces.DataSource;

public class ConsultaGatewayImpl implements ConsultaGateway {

    private final DataSource dataSource;

    public ConsultaGatewayImpl(DataSource dataSource) {
        this.dataSource = dataSource;
    }

    @Override
    public void agendarConsulta(ConsultaDTO consultaDTO) {
        this.dataSource.agendarConsulta(consultaDTO);
    }
}
