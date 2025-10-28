// src/main/java/com/example/demo/model/Experience.java
package com.example.demo.model;

import java.util.List;

public record Experience(
    String title,
    String company,
    String duration,
    List<String> description
) {}