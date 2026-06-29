package com.re.it212_vuduchuyhoang_hackathon.checkout;

public class LubeSwitchStrategy implements ModdingStrategy {

    @Override
    public String getType() {
        return "LUBE_SWITCH";
    }

    @Override
    public double calculate(ModService mod) {
        System.out.println("Đang apply mỡ bôi trơn Krytox 205g0 cho switch...");
        return 3000 * mod.getQuantity();
    }
}