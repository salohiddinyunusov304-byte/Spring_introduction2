package org.example;

import java.util.Random;

public class Performace {
    public void perform() {
        if (new Random().nextBoolean()) {
            System.out.println("Konsert boshlandi....");
        }
        else {
            throw new RuntimeException();
        }
    }

}
