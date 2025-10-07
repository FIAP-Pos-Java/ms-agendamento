package br.com.medtech.msagendamento.core.domain.entities;

import java.time.LocalDateTime;
import java.util.UUID;

public class Consulta {

    private UUID id;
    private LocalDateTime dataHora;
    private StatusDaConsulta status;

    private UUID medicoId;
    private UUID pacienteId;

    public Consulta(UUID id, LocalDateTime dataHora, StatusDaConsulta status, UUID medicoId, UUID pacienteId) {
        this.id = id;
        this.dataHora = dataHora;
        this.status = status;
        this.medicoId = medicoId;
        this.pacienteId = pacienteId;

        validateId();
        validateDataHora();
        validateStatus();
        validateMedicoId();
        validatePacienteId();
    }

    public void validateId() {
        if (id == null) {
            throw new IllegalArgumentException("O identificador da consulta não pode ser nulo.");
        }
    }

    public void validateDataHora() {
        if (dataHora == null) {
            throw new IllegalArgumentException("A data da consulta não pode ser nula.");
        }
        if (dataHora.isBefore(LocalDateTime.now())) {
            throw new IllegalArgumentException("A consulta deve ser agendada para data atual ou futura.");
        }
    }

    public void validateStatus() {
        if (status == null) {
            throw new IllegalArgumentException("O status da consulta não pode ser nulo.");
        }
    }

    public void validateMedicoId() {
        if (medicoId == null) {
            throw new IllegalArgumentException("O identificador do médico não pode ser nulo.");
        }
    }

    public void validatePacienteId() {
        if (pacienteId == null) {
            throw new IllegalArgumentException("O identificador do paciente não pode ser nulo.");
        }
    }

    public UUID getId() {
        return id;
    }

    public void setId(UUID id) {
        this.id = id;
    }

    public LocalDateTime getDataHora() {
        return dataHora;
    }

    public void setDataHora(LocalDateTime dataHora) {
        this.dataHora = dataHora;
    }

    public StatusDaConsulta getStatus() {
        return status;
    }

    public void setStatus(StatusDaConsulta status) {
        this.status = status;
    }

    public UUID getMedicoId() {
        return medicoId;
    }

    public void setMedicoId(UUID medicoId) {
        this.medicoId = medicoId;
    }

    public UUID getPacienteId() {
        return pacienteId;
    }

    public void setPacienteId(UUID pacienteId) {
        this.pacienteId = pacienteId;
    }
}
