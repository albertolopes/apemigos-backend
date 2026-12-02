package org.apemigos.eventos.dto;

import lombok.*;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class EventoApoioInstitucionalDTO {
    private Long id;
    private String nome;
    private String logo;
    private String url;
    private Integer ordem;
}
