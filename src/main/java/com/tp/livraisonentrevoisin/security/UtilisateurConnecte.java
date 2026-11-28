package com.tp.livraisonentrevoisin.security;

import com.tp.livraisonentrevoisin.dao.entities.Utilisateur;
import com.tp.livraisonentrevoisin.dao.enums.Role;
import lombok.Getter;
import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.core.userdetails.UserDetails;

import java.util.Collection;
import java.util.List;

public class UtilisateurConnecte implements UserDetails {

    @Getter private final Long id;
    @Getter private final Role role;
    private final String email;
    private final String motDePasse;
    private final boolean actif;

    public UtilisateurConnecte(Utilisateur u) {
        this.id = u.getId();
        this.role = u.getRole();
        this.email = u.getEmail();
        this.motDePasse = u.getMotDePasse();
        this.actif = u.isActif();
    }

    @Override
    public Collection<? extends GrantedAuthority> getAuthorities() {
        return List.of(new SimpleGrantedAuthority("ROLE_" + role.name()));
    }

    @Override
    public String getPassword() {
        return motDePasse;
    }

    @Override
    public String getUsername() {
        return email;
    }

    @Override
    public boolean isEnabled() {
        return actif;
    }

}
