package com.dm3.bliblioteca.DTO.request;

import jakarta.validation.constraints.NotNull;
import lombok.*;

import java.time.LocalDate;

@Setter
@Getter
@NoArgsConstructor
@AllArgsConstructor
public class CarteirinhaRequestDTO {

    @NotNull
    private long usuarioId;
    private LocalDate dataEmissao = LocalDate.now();


}
