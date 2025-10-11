package br.com.medtech.msagendamento.core.interfaces;

import br.com.medtech.msagendamento.core.dtos.ConsultaDTO;

import java.util.UUID;

public interface DataSource {

    void agendarConsulta(ConsultaDTO novaConsulta);

    void cancelarConsulta(UUID consultaId);
}
