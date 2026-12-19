package com.example.lumio.services;

import com.example.lumio.exceptions.ResourceNotFoundException;
import com.example.lumio.models.ContractType;
// import org.springframework.context.annotation.Profile;
import com.example.lumio.models.UserProfile;

import lombok.NoArgsConstructor;

import java.util.ArrayList;
import java.util.List;

import org.springframework.stereotype.Service;

// import lombok.AllArgsConstructor;
// import lombok.NoArgsConstructor;

@Service
// @NoArgsConstructor
// @AllArgsConstructor
public class UserProfileService {
    // private final UserProfile userProfile;
    private final List<UserProfile> profiles = new ArrayList<>();
    private long nextId = 1;

    public UserProfileService(DeviceService deviceService) {
            profiles.add(new UserProfile(
            nextId++,
            "Thomas Laurent",
            "thomas.laurent@lumio.fr",
            ContractType.HEURES_PLEINES_CREUSES,
            "Île-de-France",
            true,
            new ArrayList<>(deviceService.getAllDevices()),
            142.0,
            88
        ));
    }
        /* this.userProfile = new UserProfile(
        1L,
        "Thomas Laurent",
        "thomas.laurent@lumio.fr",
        ContractType.HEURES_PLEINES_CREUSES,
        "Île-de-France",
        true,
        deviceService.getAllDevices(),
        142.0,
        88 */ 

    /* public UserProfile getProfile() {
        return userProfile;
    } */ 
    public List<UserProfile> getAllUserProfiles() {
        return profiles;
    }

    public UserProfile getProfileById(long id) {
        return profiles.stream().filter(profile -> profile.getId().equals(id)).findFirst()
        .orElseThrow(() -> new ResourceNotFoundException("Utilisateur introuvable avec l'id : " + id));
    }

    public UserProfile addProfile(UserProfile userProfile) {
        if (userProfile == null || userProfile.getFullName() == null || userProfile.getEmail() == null) {
            throw new IllegalArgumentException("Le nom complet et l'email sont obligatoires");
        }
        if (userProfile.getTotalSavings() == null) {
            userProfile.setTotalSavings(0.0);
        }
        if (userProfile.getLumioScore() == null) {
            userProfile.setLumioScore(0);
        }
        if (userProfile.getDevices() == null) {
            userProfile.setDevices(new ArrayList<>());
        }

        userProfile.setId(nextId++);
        profiles.add(userProfile);
        return userProfile;
    }

    public UserProfile updateProfile(Long id, UserProfile updated) {
        UserProfile existing = getProfileById(id);

        if (updated.getFullName() != null) {
            existing.setFullName(updated.getFullName());
        }
        if (updated.getEmail() != null) {
            existing.setEmail(updated.getEmail());
        }
        if (updated.getContractType() != null) {
            existing.setContractType(updated.getContractType());
        }
        if (updated.getRegion() != null) {
            existing.setRegion(updated.getRegion());
        }
        existing.setHasSolarPanels(updated.isHasSolarPanels());
        return existing;
    }

    public UserProfile addSavings(Long id, double euros) {
        // return userProfile.setTotalSavings(userProfile.getTotalSavings() + euros);
        if(euros < 0 ) {
            throw new IllegalArgumentException("Le montant d'économie doit être positif");
        }
        UserProfile existing = getProfileById(id);

        double newTotal = Math.round((existing.getTotalSavings() + euros) * 100.0) / 100.0;
        existing.setTotalSavings(newTotal);
        existing.setLumioScore(existing.getLumioScore() + 5);
        return existing;
    }

    public void deletUserProfile(Long id) {
        // devices.removeIf(device -> device.getId().equals(id));
        profiles.removeIf(profile -> profile.getId().equals(id));
    }
}
