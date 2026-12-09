package com.dailyflow.userservice.dto;

import java.time.LocalDateTime;

public class UserProfileResponse {

    private Long id;
    private Long authUserId;
    private String name;
    private String email;
    private String phone;
    private String profileImage;
    private LocalDateTime createdAt;
    private LocalDateTime updatedAt;

    public UserProfileResponse() {
    }

    public UserProfileResponse(
            Long id,
            Long authUserId,
            String name,
            String email,
            String phone,
            String profileImage,
            LocalDateTime createdAt,
            LocalDateTime updatedAt) {

        this.id = id;
        this.authUserId = authUserId;
        this.name = name;
        this.email = email;
        this.phone = phone;
        this.profileImage = profileImage;
        this.createdAt = createdAt;
        this.updatedAt = updatedAt;
    }

    public Long getId() {
        return id;
    }

    public Long getAuthUserId() {
        return authUserId;
    }

    public String getName() {
        return name;
    }

    public String getEmail() {
        return email;
    }

    public String getPhone() {
        return phone;
    }

    public String getProfileImage() {
        return profileImage;
    }

    public LocalDateTime getCreatedAt() {
        return createdAt;
    }

    public LocalDateTime getUpdatedAt() {
        return updatedAt;
    }
}
