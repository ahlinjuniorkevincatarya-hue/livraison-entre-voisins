package com.tp.livraisonentrevoisin.security;

import com.tp.livraisonentrevoisin.dao.entities.Utilisateur;
import com.tp.livraisonentrevoisin.dao.repositories.UtilisateurRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@RequiredArgsConstructor
public class UtilisateurDetailsService implements UserDetailsService {

    private final UtilisateurRepository utilisateurRepository;

    @Override
    @Transactional(readOnly = true)
    public UserDetails loadUserByUsername(String email) throws UsernameNotFoundException{
        Utilisateur u = utilisateurRepository.findByEmail(email).orElseThrow(()-> new UsernameNotFoundException("Compte Introuvable"));
        return new UtilisateurConnecte(u);
    }
}
