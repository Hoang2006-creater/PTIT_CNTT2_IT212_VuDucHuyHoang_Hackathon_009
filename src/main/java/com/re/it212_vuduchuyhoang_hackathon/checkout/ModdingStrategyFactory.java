package com.re.it212_vuduchuyhoang_hackathon.checkout;

import java.util.HashMap;
import java.util.Map;

public class ModdingStrategyFactory {

    private static final Map<String, ModdingStrategy> strategies = new HashMap<>();

    static {
        register(new LubeSwitchStrategy());
        register(new TapeModStrategy());
        register(new CaseFoamStrategy());
        register(new SolderingStrategy());
    }

    public static void register(ModdingStrategy strategy) {
        strategies.put(strategy.getType(), strategy);
    }

    public static ModdingStrategy getStrategy(String type) {
        ModdingStrategy strategy = strategies.get(type);

        if(strategy == null){
            throw new RuntimeException("Dịch vụ mod này chưa được xưởng hỗ trợ");
        }

        return strategy;
    }
}