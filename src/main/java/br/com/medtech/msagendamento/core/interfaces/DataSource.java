package br.com.medtech.msagendamento.core.interfaces;

import br.com.medtech.msagendamento.core.dtos.ConsultaDTO;

public interface DataSource {

    void agendarConsulta(ConsultaDTO novaConsulta);
}
