
package com.finwise.backend.service;

import com.finwise.backend.entity.Profile;
import com.finwise.backend.repository.ProfileRepository;
import org.springframework.stereotype.Service;

import java.util.Optional;
import java.util.UUID;

@Service
public class ProfileService {

    private final ProfileRepository profileRepository;

    public ProfileService(ProfileRepository profileRepository) {
        this.profileRepository = profileRepository;
    }

    public Optional<Profile> findById(UUID id) {
        return profileRepository.findById(id);
    }

    public Profile save(Profile profile) {
        return profileRepository.save(profile);
    }

    public boolean existsById(UUID id) {
        return profileRepository.existsById(id);
    }
}
