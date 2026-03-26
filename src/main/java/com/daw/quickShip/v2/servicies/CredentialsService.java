package com.daw.quickShip.v2.servicies;

import com.daw.quickShip.v2.DTOs.RegisterCredentialsDTO;
import com.daw.quickShip.v2.entities.security.Credentials;

import java.util.Optional;

public interface CredentialsService {

    void register(RegisterCredentialsDTO registerCredentialsDTO);
    Optional<Credentials> findByUsername(String username);
}
