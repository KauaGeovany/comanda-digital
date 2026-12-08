package br.com.bomefit.comandadigital.dto.catalogo;

import jakarta.validation.Valid;
import jakarta.validation.constraints.NotNull;

public record PratoComFichaRequest(
    @NotNull @Valid PratoRequest prato,
    @NotNull @Valid FichaTecnicaRequest ficha
) {}
