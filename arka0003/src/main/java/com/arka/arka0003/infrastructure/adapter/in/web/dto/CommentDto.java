package com.arka.arka0003.infrastructure.adapter.in.web.dto;

import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.time.LocalDateTime;

@NoArgsConstructor
@Getter
@Setter
public class CommentDto {

    //private String autor;
    private int calificacion;
    private LocalDateTime fechaCreacion;
    private String contenido;


}
