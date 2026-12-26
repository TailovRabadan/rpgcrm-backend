package com.rpgcrm.backend.service;

import com.rpgcrm.backend.dto.AuthResponse;
import com.rpgcrm.backend.dto.HeroResponse;
import com.rpgcrm.backend.dto.LoginRequest;
import com.rpgcrm.backend.dto.RegisterHeroRequest;
import com.rpgcrm.backend.entity.*;
import com.rpgcrm.backend.repository.*;
import com.rpgcrm.backend.security.JwtService;
import lombok.RequiredArgsConstructor;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Set;

@Service
@RequiredArgsConstructor

public class HeroService {
    private final HeroRepository heroRepository;
    private final GuildRepository guildRepository;
    private final DepartmentRepository departmentRepository;
    private final CharacterClassesRepository characterClassesRepository;
    private final RoleRepository roleRepository;
    private final PasswordEncoder passwordEncoder;
    private final JwtService jwtService;

    @Transactional
    public HeroResponse registerHero(RegisterHeroRequest request) {
        if (heroRepository.findByUsername(request.username()).isPresent()) {
            throw new IllegalArgumentException("Username \"" + request.username() + "\" already exist");
        }
        if (heroRepository.findByEmail(request.email()).isPresent()){
            throw new IllegalArgumentException(("Email already taken"));
        }

        Guild guild = guildRepository.findById(request.guildId())
                .orElseThrow(() -> new IllegalArgumentException("Couldn't find Guild(branch) with such ID:" + request.guildId()));

        Department department = null;
        if(request.departmentId() != null) {
            department = departmentRepository.findById(request.departmentId())
                    .orElseThrow(() -> new IllegalArgumentException("Couldn't find department with such ID: " + request.departmentId()));
        }

        CharacterClass characterClass = characterClassesRepository.findByCode(request.characterClassCode())
                .orElseThrow(() -> new IllegalArgumentException("Couldn't find the character class with such code: " + request.characterClassCode()));

        Role memberRole = roleRepository.findByName("ROLE_MEMBER")
                .orElseThrow(() -> new IllegalArgumentException("Default role ROLE_MEMBER not found in database"));

        Hero hero = Hero.builder()
                .guild(guild)
                .department(department)
                .characterClass(characterClass)
                .username(request.username())
                .email(request.email())
                .passwordHash(passwordEncoder.encode(request.password()))
                .roles(Set.of(memberRole))
                .build();
        Hero savedHero = heroRepository.save(hero);
        return HeroResponse.fromEntity(savedHero);

    }

    @Transactional(readOnly = true)
    public List<HeroResponse> getGuildLeaderboard(Long guildId){
        return heroRepository.findAllByGuildIdOrderByCurrentLevelDesc(guildId).stream()
                .map(HeroResponse::fromEntity)
                .toList();
    }

    @Transactional(readOnly = true)
    public AuthResponse login(LoginRequest request) {
        Hero hero = heroRepository.findByUsername(request.username())
                .orElseThrow(() -> new IllegalArgumentException("Incorrect username or password"));

        if (!passwordEncoder.matches(request.password(), hero.getPasswordHash()))
        {
            throw new IllegalArgumentException(("Invalid username or password"));
        }

        String token = jwtService.generateToken(hero);
        return new AuthResponse(token, "Bearer", HeroResponse.fromEntity(hero));
    }
}
