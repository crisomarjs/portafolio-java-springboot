package com.portafolio.my_portfolio_backend.model;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class PersonalInfo {
    private Long id;
    private String firtsName;
    private String lastName;
    private String title;
    private String profileDescription;
    private String profileImageUrl;
    private String vearsOfExperience;
    private String email;
    private String phone;
    private String linkdinUrl;
    private String githubUrl;
}
