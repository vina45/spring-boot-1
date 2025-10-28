// src/main/java/com/example/demo/model/Education.java
package com.example.demo.model;

public record Education(
    String degree,
    String field,
    String institution,
    String duration,
    String grade
) {}