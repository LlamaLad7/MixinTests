package com.llamalad7.mixintests.tests.targets;

public class BridgeChildTarget extends BridgeParentTarget<Number> {
    @Override
    protected void box() {
        foo(10);
    }

    public void newFoo(Number value) {
        print(value);
    }
}
