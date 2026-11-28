package com.tp.livraisonentrevoisin.web.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

public record ChangerMotDePasseRequest(
        @NotBlank String ancienMotDePasse,
        @NotBlank @Size(min = 6, message = "6 caracteres minimum") String nouveauMotDePasse ){
}
