// src/main/java/com/example/demo/PortfolioController.java
package com.example.demo;

import com.example.demo.model.*; // Import all your model classes
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;
import java.util.List;

@RestController
public class PortfolioController {

    @GetMapping("/portfolio")
    public PortfolioData getPortfolioData() {
        // 1. Create PersonalInfo
        PersonalInfo info = new PersonalInfo(
            "kotra vinay raj",
            "Full-Stack Developer & Computer Science Student",
            "vinayrajkotra@gmail.com",
            "+91 7075902708",
            "Tamil Nadu, India",
            "https://www.linkedin.com/in/kotra-vinayraj-2b1359334/",
            "https://github.com/vina45",
            "https://drive.google.com/file/d/1AHwpkLK1BXYIUuFA2nyXNmvzxUMcGq1r/view?usp=drive_link",
            "A dedicated and results-oriented Computer Science student at SRM University with a 9.81 CGPA..."
        );

        // 2. Create list of Skills
        List<Skill> skills = List.of(
            new Skill("Python", "Languages and Frameworks"),
            new Skill("JavaScript (ES6+)", "Languages and Frameworks"),
            new Skill("React.js", "Languages and Frameworks"),
            new Skill("MySQL", "Tools and Technologies"),
            new Skill("Figma", "Design and Simulation Tools")
            // Add all your other skills here...
        );

        // 3. Create list of Experiences
        List<Experience> experiences = List.of(
            new Experience(
                "Full Stack Developer (Freelance Project)",
                "Hydrowaves",
                "June 2025 - July 2025",
                List.of(
                    "Engineered and deployed a full-stack website independently...",
                    "Optimized on-page and technical SEO to achieve a 95+ performance score..."
                    // Add other description points
                )
            )
        );
        
        // 4. Create list of Projects
        // ... create your project data similarly ...
        List<Project> projects = List.of(
            new Project(
                "PROJECT 2D GAMES",
                "Architected and developed a Python-based multi-game platform...",
                List.of("Python", "Tkinter", "MySQL", "GUI Development")
            )
        );

        // 5. Create list of Education
        // ... create your education data similarly ...
        List<Education> education = List.of(
            new Education(
                "Bachelor of Technology",
                "Computer Science",
                "SRM University Ramapuram",
                "June 2023 - May 2027",
                "CGPA: 9.81"
            )
            // Add your other education records
        );

        // 6. Combine everything into the main PortfolioData object and return it
        return new PortfolioData(info, skills, experiences, projects, education);
    }
}