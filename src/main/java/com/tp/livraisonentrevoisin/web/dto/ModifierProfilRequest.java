package com.tp.livraisonentrevoisin.web.dto;

import jakarta.validation.constraints.NotBlank;

public record ModifierProfilRequest(@NotBlank String nom, String adresse, String nomAgence) {
}
