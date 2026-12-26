package com.llamalad7.mixintests.tests.targets;

import com.llamalad7.mixintests.harness.tests.TestBox;

import java.lang.reflect.Method;

public class UniqueTarget extends TestBox {
    @Override
    protected void box() {
        for (Method declaredMethod : getClass().getDeclaredMethods()) {
            print(declaredMethod);
        }
        try {
            getClass().getDeclaredMethod("myMethod");
            print("myMethod found");
        } catch (NoSuchMethodException e) {
            print("myMethod not found");
        }
    }
}
