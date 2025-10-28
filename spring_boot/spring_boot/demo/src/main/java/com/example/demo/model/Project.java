// src/main/java/com/example/demo/model/Project.java
package com.example.demo.model;

import java.util.List;

public record Project(
    String title,
    String description,
    List<String> technologies
) {}