package com.re.it212_vuduchuyhoang_hackathon.checkout;

public class KeyboardModdingService {

    public Quotation calculateModdingCost(KeyboardOrder order){

        double total = 0;

        System.out.println("Bắt đầu tính toán chi phí custom cho kit: "
                + order.getKitName());

        for(ModService mod : order.getService()){

            ModdingStrategy strategy =
                    ModdingStrategyFactory.getStrategy(mod.getType());

            total += strategy.calculate(mod);
        }

        return new Quotation(order.getId(), total, "DRAFT");
    }
}