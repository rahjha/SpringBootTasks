package com.codetoelevate.week1.Impl;

import com.codetoelevate.week1.Syrup;
import org.springframework.boot.autoconfigure.condition.ConditionalOnProperty;
import org.springframework.stereotype.Component;

@Component
@ConditionalOnProperty(name = "syrup.property", havingValue="chocolate")
public class ChocolateSyrup implements Syrup {
    @Override
    public void getSyrupType() {
        System.out.println("Chocolate Syrup");
    }
}
