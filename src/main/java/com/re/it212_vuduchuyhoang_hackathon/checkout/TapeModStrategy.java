package com.re.it212_vuduchuyhoang_hackathon.checkout;

public class TapeModStrategy implements ModdingStrategy {

    @Override
    public String getType() {
        return "TAPE_MOD";
    }

    @Override
    public double calculate(ModService mod) {
        System.out.println("Đang dán 3 lớp Tempest Tape Mod vào PCB...");
        return 50000;
    }
}