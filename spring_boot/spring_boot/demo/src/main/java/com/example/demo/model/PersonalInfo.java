// src/main/java/com/example/demo/model/PersonalInfo.java
package com.example.demo.model;

public record PersonalInfo(
    String name,
    String title,
    String email,
    String phone,
    String location,
    String linkedin,
    String github,
    String resume,
    String about
) {}