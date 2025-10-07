package br.com.medtech.msagendamento.core.gateways;

import br.com.medtech.msagendamento.core.dtos.ConsultaDTO;

public interface ConsultaGateway {

    void agendarConsulta(ConsultaDTO consultaDTO);
}
