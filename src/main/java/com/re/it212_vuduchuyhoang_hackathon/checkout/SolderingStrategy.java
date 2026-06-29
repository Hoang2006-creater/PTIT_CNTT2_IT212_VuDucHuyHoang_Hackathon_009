package com.re.it212_vuduchuyhoang_hackathon.checkout;

public class SolderingStrategy implements ModdingStrategy {

    @Override
    public String getType() {
        return "SOLDERING";
    }

    @Override
    public double calculate(ModService mod) {
        System.out.println("Đang hàn switch trực tiếp lên PCB...");
        return 5000 * mod.getQuantity();
    }
}