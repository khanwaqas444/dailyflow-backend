
package com.dailyflow.userservice.service;

import com.dailyflow.userservice.dto.UserProfileRequest;
import com.dailyflow.userservice.dto.UserProfileResponse;
import com.dailyflow.userservice.entity.UserProfile;
import com.dailyflow.userservice.repository.UserProfileRepository;

import org.springframework.stereotype.Service;

@Service
public class UserProfileService {

    private final UserProfileRepository repository;

    public UserProfileService(UserProfileRepository repository) {
        this.repository = repository;
    }

    public UserProfileResponse createProfile(
            UserProfileRequest request) {

        if (repository.existsByAuthUserId(
                request.getAuthUserId())) {
            throw new IllegalArgumentException(
                    "Profile already exists");
        }

        UserProfile profile = new UserProfile();

        profile.setAuthUserId(request.getAuthUserId());
        profile.setName(request.getName());
        profile.setEmail(request.getEmail());
        profile.setPhone(request.getPhone());
        profile.setProfileImage(request.getProfileImage());

        UserProfile savedProfile = repository.save(profile);

        return convertToResponse(savedProfile);
    }

    public UserProfileResponse getProfile(Long authUserId) {

        UserProfile profile = repository
                .findByAuthUserId(authUserId)
                .orElseThrow(() -> new IllegalArgumentException(
                        "Profile not found"));

        return convertToResponse(profile);
    }

    public UserProfileResponse updateProfile(
            Long authUserId,
            UserProfileRequest request) {

        UserProfile profile = repository
                .findByAuthUserId(authUserId)
                .orElseThrow(() -> new IllegalArgumentException(
                        "Profile not found"));

        if (request.getName() != null) {
            profile.setName(request.getName());
        }

        if (request.getEmail() != null) {
            profile.setEmail(request.getEmail());
        }

        if (request.getPhone() != null) {
            profile.setPhone(request.getPhone());
        }

        if (request.getProfileImage() != null) {
            profile.setProfileImage(
                    request.getProfileImage());
        }

        UserProfile updatedProfile = repository.save(profile);

        return convertToResponse(updatedProfile);
    }

    private UserProfileResponse convertToResponse(
            UserProfile profile) {

        return new UserProfileResponse(
                profile.getId(),
                profile.getAuthUserId(),
                profile.getName(),
                profile.getEmail(),
                profile.getPhone(),
                profile.getProfileImage(),
                profile.getCreatedAt(),
                profile.getUpdatedAt());
    }
}
