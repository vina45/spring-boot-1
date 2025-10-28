// src/main/java/com/example/demo/model/PortfolioData.java
package com.example.demo.model;

import java.util.List;

// Using record for concise, immutable data carriers
public record PortfolioData(
    PersonalInfo personalInfo,
    List<Skill> skillsData,
    List<Experience> experienceData,
    List<Project> projectsData,
    List<Education> educationData
    // Add other top-level fields here if needed
) {}