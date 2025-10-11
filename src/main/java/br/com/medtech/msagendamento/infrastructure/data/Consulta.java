package br.com.medtech.msagendamento.infrastructure.data;

import br.com.medtech.msagendamento.core.domain.entities.StatusDaConsulta;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.time.LocalDateTime;
import java.util.UUID;

@Getter
@Setter
@Entity
@AllArgsConstructor
@NoArgsConstructor
@Table(name="tb_consulta_agendamento")
public class Consulta {

    @Id
    private UUID id;

    @Column(nullable = false)
    private LocalDateTime dataHora;

    @Column(nullable = false)
    @Enumerated(EnumType.STRING)
    private StatusDaConsulta status;

    @Column(nullable = false)
    private UUID medicoId;

    @Column(nullable = false)
    private UUID pacienteId;
}
