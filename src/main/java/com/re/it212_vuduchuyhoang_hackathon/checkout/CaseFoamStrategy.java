package com.re.it212_vuduchuyhoang_hackathon.checkout;

public class CaseFoamStrategy implements ModdingStrategy {

    @Override
    public String getType() {
        return "CASE_FOAM";
    }

    @Override
    public double calculate(ModService mod) {
        System.out.println("Đang cắt và lót Poron foam vào đáy case...");
        return 100000;
    }
}