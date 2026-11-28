package com.tp.livraisonentrevoisin.web.controller;

import com.tp.livraisonentrevoisin.security.UtilisateurConnecte;
import com.tp.livraisonentrevoisin.service.AdministrationService;
import com.tp.livraisonentrevoisin.web.dto.AgenceReponse;
import com.tp.livraisonentrevoisin.web.dto.QuartierReponse;
import com.tp.livraisonentrevoisin.web.dto.QuartierRequest;
import com.tp.livraisonentrevoisin.web.dto.UtilisateurReponse;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/admin")
@RequiredArgsConstructor
public class AdminController {

    private final AdministrationService administrationService;

    // moi.getId() en paramètre : provisoire, il viendra de l'utilisateur connecté

    @GetMapping("/agences/a-valider")
    public List<AgenceReponse> agencesAValider(@AuthenticationPrincipal UtilisateurConnecte moi) {
        return administrationService.listerAgencesAValider(moi.getId()).stream().map(AgenceReponse::from).toList();
    }

    @PatchMapping("/agences/{agenceId}/validation")
    public AgenceReponse valider(@AuthenticationPrincipal UtilisateurConnecte moi, @PathVariable Long agenceId) {
        return AgenceReponse.from(administrationService.validerAgence(moi.getId(), agenceId));
    }

    @PatchMapping("/utilisateurs/{id}/blocage")
    public UtilisateurReponse bloquer(@AuthenticationPrincipal UtilisateurConnecte moi, @PathVariable Long id) {
        return UtilisateurReponse.from(administrationService.bloquer(moi.getId(), id));
    }

    @PatchMapping("/utilisateurs/{id}/deblocage")
    public UtilisateurReponse debloquer(@AuthenticationPrincipal UtilisateurConnecte moi, @PathVariable Long id) {
        return UtilisateurReponse.from(administrationService.debloquer(moi.getId(), id));
    }

    @PostMapping("/quartiers")
    @ResponseStatus(HttpStatus.CREATED)
    public QuartierReponse creerQuartier(@AuthenticationPrincipal UtilisateurConnecte moi, @Valid @RequestBody QuartierRequest r) {
        return QuartierReponse.from(administrationService.creerQuartier(moi.getId(), r.nom(), r.ville()));
    }

    @PutMapping("/quartiers/{id}")
    public QuartierReponse modifierQuartier(@AuthenticationPrincipal UtilisateurConnecte moi, @PathVariable Long id,
                                            @Valid @RequestBody QuartierRequest r) {
        return QuartierReponse.from(administrationService.modifierQuartier(moi.getId(), id, r.nom(), r.ville()));
    }
}
