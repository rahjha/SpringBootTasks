package com.codetoelevate.week1.Impl;

import com.codetoelevate.week1.Syrup;
import org.springframework.boot.autoconfigure.condition.ConditionalOnProperty;
import org.springframework.context.annotation.Primary;
import org.springframework.stereotype.Component;

@Component
//@Primary
@ConditionalOnProperty(name = "syrup.property", havingValue="strawberry")
public class StrawberrySyrup implements Syrup {
    @Override
    public void getSyrupType() {
        System.out.println("Strawberry Syrup");
    }
}
