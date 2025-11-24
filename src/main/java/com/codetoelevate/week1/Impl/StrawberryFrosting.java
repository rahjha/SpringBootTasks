package com.codetoelevate.week1.Impl;

import com.codetoelevate.week1.Frosting;
import org.springframework.boot.autoconfigure.condition.ConditionalOnProperty;
import org.springframework.stereotype.Component;

@Component
@ConditionalOnProperty(name = "frosting.property", havingValue="strawberry")
public class StrawberryFrosting implements Frosting {
    @Override
    public void getFrostingType() {
        System.out.println("Strawberry frosting");
    }
}
