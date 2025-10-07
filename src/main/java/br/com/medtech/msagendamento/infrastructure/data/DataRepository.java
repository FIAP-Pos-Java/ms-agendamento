package br.com.medtech.msagendamento.infrastructure.data;

import br.com.medtech.msagendamento.core.dtos.ConsultaDTO;
import br.com.medtech.msagendamento.core.interfaces.DataSource;
import br.com.medtech.msagendamento.infrastructure.datamappers.ConsultaMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Repository;

@Repository
public class DataRepository implements DataSource {

    @Autowired
    ConsultaRepository repository;

    @Override
    public void agendarConsulta(ConsultaDTO novaConsulta) {
        Consulta consulta = ConsultaMapper.toEntity(novaConsulta);
        this.repository.save(consulta);
    }
}
