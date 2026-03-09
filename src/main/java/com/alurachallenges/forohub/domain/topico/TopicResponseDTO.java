package com.alurachallenges.forohub.domain.topico;

import java.time.LocalDateTime;

public record TopicResponseDTO(
                Long id,
                String titulo,
                String mensaje,
                LocalDateTime fechaCreacion,
                String estado,
                String autor,
                String curso) {
}
