package com.tp.livraisonentrevoisin.web.controller;

import com.tp.livraisonentrevoisin.security.UtilisateurConnecte;
import com.tp.livraisonentrevoisin.service.UtilisateurService;
import com.tp.livraisonentrevoisin.web.dto.ChangerMotDePasseRequest;
import com.tp.livraisonentrevoisin.web.dto.ModifierProfilRequest;
import com.tp.livraisonentrevoisin.web.dto.UtilisateurReponse;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/profil")
@RequiredArgsConstructor
public class ProfilController {

    private final UtilisateurService utilisateurService;

    @GetMapping
    public UtilisateurReponse modifier(@AuthenticationPrincipal UtilisateurConnecte moi){
        return UtilisateurReponse.from(utilisateurService.consulterProfil(moi.getId()));
    }

    @PutMapping
    public UtilisateurReponse modifier(@AuthenticationPrincipal UtilisateurConnecte moi,
                                       @Valid @RequestBody ModifierProfilRequest r){
        return UtilisateurReponse.from(utilisateurService.modifierProfil(moi.getId(), r.nom(), r.adresse(), r.nomAgence()));
    }

    @PatchMapping("/mot-de-passe")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void changerMotDePasse(@AuthenticationPrincipal UtilisateurConnecte moi,
                                  @Valid @RequestBody ChangerMotDePasseRequest r){
        utilisateurService.changerMotDePasse(moi.getId(), r.ancienMotDePasse(), r.nouveauMotDePasse());
    }
}
