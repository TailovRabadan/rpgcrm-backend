package com.rpgcrm.backend.security;

import com.rpgcrm.backend.entity.Hero;
import com.rpgcrm.backend.repository.HeroRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.core.userdetails.User;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.HashSet;
import java.util.Set;

@Service
@RequiredArgsConstructor

public class HeroUserDetailsService {

    private final HeroRepository heroRepository;

    @Transactional(readOnly = true)
    public UserDetails loadUserByUsername(String username) throws UsernameNotFoundException {
        Hero hero = heroRepository.findByUsername(username)
                .orElseThrow(() -> new UsernameNotFoundException("Can't find hero(employee) with such username: " + username));

        Set<GrantedAuthority> authorities = new HashSet<>();

        hero.getRoles().forEach(role -> {
            authorities.add(new SimpleGrantedAuthority(role.getName()));
            if (role.getPermissions() != null){
                role.getPermissions().forEach(perm ->
                    authorities.add(new SimpleGrantedAuthority(perm.getCode()))
                );
            }
        });

        return User.builder()
                .username(hero.getUsername())
                .password(hero.getPasswordHash())
                .authorities(authorities)
                .build();
    }
}
