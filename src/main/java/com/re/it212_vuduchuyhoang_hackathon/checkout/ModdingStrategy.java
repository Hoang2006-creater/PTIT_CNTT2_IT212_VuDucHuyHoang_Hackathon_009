package com.re.it212_vuduchuyhoang_hackathon.checkout;

public interface ModdingStrategy {
    String getType();
    double calculate(ModService mod);
}