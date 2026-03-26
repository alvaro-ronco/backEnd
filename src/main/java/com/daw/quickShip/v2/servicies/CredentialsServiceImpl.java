package com.daw.quickShip.v2.servicies;

import com.daw.quickShip.v2.DTOs.RegisterCredentialsDTO;
import com.daw.quickShip.v2.entities.security.Credentials;
import com.daw.quickShip.v2.repositories.CredentialsRepository;
import com.daw.quickShip.v2.utils.PasswordValidator;
import lombok.RequiredArgsConstructor;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.Optional;

@Service
@RequiredArgsConstructor
public class CredentialsServiceImpl implements CredentialsService {

    private final CredentialsRepository credentialsRepository;
    private final PasswordEncoder encoder;

    @Override
    @Transactional
    public void register(RegisterCredentialsDTO dto) {

        // Validate password strength
        PasswordValidator.isPasswordValid(dto.password());

        // Build credentials entity
        Credentials credentials = Credentials.builder()
                .username(dto.username())
                .password(encoder.encode(dto.password()))
                .user(dto.user())
                .roles(dto.roles())
                .build();

        credentialsRepository.save(credentials);
    }

    @Override
    public Optional<Credentials> findByUsername(String username) {
        return credentialsRepository.findByUsername(username);
    }
}
