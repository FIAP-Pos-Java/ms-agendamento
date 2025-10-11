package br.com.medtech.msagendamento.core.gateways;

import br.com.medtech.msagendamento.core.dtos.ConsultaDTO;

import java.util.UUID;

public interface ConsultaGateway {

    void agendarConsulta(ConsultaDTO consultaDTO);

    void cancelarConsulta(UUID consultaId);
}
