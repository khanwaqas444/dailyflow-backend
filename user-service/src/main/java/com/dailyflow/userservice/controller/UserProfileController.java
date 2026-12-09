
package com.dailyflow.userservice.controller;

import com.dailyflow.userservice.dto.UserProfileRequest;
import com.dailyflow.userservice.dto.UserProfileResponse;
import com.dailyflow.userservice.service.UserProfileService;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/v1/users")
public class UserProfileController {

    private final UserProfileService userProfileService;

    public UserProfileController(
            UserProfileService userProfileService) {
        this.userProfileService = userProfileService;
    }

    @PostMapping
    public ResponseEntity<UserProfileResponse> createProfile(
            @RequestBody UserProfileRequest request) {

        UserProfileResponse response =
                userProfileService.createProfile(request);

        return ResponseEntity
                .status(HttpStatus.CREATED)
                .body(response);
    }

    @GetMapping("/{authUserId}")
    public ResponseEntity<UserProfileResponse> getProfile(
            @PathVariable Long authUserId) {

        UserProfileResponse response =
                userProfileService.getProfile(authUserId);

        return ResponseEntity.ok(response);
    }

    @PutMapping("/{authUserId}")
    public ResponseEntity<UserProfileResponse> updateProfile(
            @PathVariable Long authUserId,
            @RequestBody UserProfileRequest request) {

        UserProfileResponse response =
                userProfileService.updateProfile(
                        authUserId, request);

        return ResponseEntity.ok(response);
    }
}
