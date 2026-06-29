package com.re.it212_vuduchuyhoang_hackathon.checkout;

public class ForceBreakStrategy implements ModdingStrategy {

    @Override
    public String getType() {
        return "FORCE_BREAK";
    }

    @Override
    public double calculate(ModService mod) {
        System.out.println("Đang thực hiện Force Break Mod...");
        return 70000;
    }
}