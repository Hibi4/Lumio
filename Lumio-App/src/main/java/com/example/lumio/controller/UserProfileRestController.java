package com.example.lumio.controller;

import java.util.List;

import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.PostMapping;

import com.example.lumio.models.UserProfile;
import com.example.lumio.services.UserProfileService;
// import lombok.AllArgsConstructor;
import lombok.RequiredArgsConstructor;

import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RestController 
@RequiredArgsConstructor 
@RequestMapping("/api/profiles")
public class UserProfileRestController {

    private final UserProfileService userProfileService;
    
    @GetMapping
    public List<UserProfile> getAllProfiles() {
        return userProfileService.getAllUserProfiles();
    }

    @GetMapping("/{id}")
    public UserProfile getProfileById(@PathVariable Long id) {
        return userProfileService.getProfileById(id);
    }

    @PostMapping("/add")
    public UserProfile addProfile(@RequestBody UserProfile userProfile) {
        return userProfileService.addProfile(userProfile);
    }

    @PutMapping("/{id}")
    public UserProfile updateUserProfile (@PathVariable Long id, @RequestBody UserProfile updatedProfile) {
        return userProfileService.updateProfile(id, updatedProfile);
    }

    /* @PostMapping("/add")
    public UserProfile addUser(@RequestBody UserProfile userProfile) {
    return userProfileService.addProfile(userProfile);
} */ 
    
    @PostMapping("/{id}/savings")
    public UserProfile addSavings(@PathVariable Long id, @RequestParam double euros) {
        return userProfileService.addSavings(id, euros);
    }

    @DeleteMapping("/delete/{id}")
    public void deleteUserProfile(@PathVariable Long id) {
        userProfileService.deletUserProfile(id);
    }

    /* (ex. POST /api/profiles/1/savings?euros=1.08) */
    /* @RequestParam (appel : POST /api/profile/savings?euros=1.08) 
    ou @PathVariable (avec @PostMapping("/savings/{euros}"), 
    appel : POST /api/profile/savings/1.08). */
}
