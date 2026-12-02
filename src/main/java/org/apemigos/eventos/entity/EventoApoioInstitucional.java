package org.apemigos.eventos.entity;

import jakarta.persistence.*;
import lombok.*;

@Entity
@Table(name = "evento_apoio_institucional")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class EventoApoioInstitucional {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "evento_id", nullable = false)
    private Evento evento;

    @Column(nullable = false)
    private String nome;

    @Column(length = 500)
    private String logo;

    @Column(length = 1000)
    private String url;

    @Column(nullable = false)
    private Integer ordem = 0;
}
