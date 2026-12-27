package com.llamalad7.mixintests.tests.targets;

import com.llamalad7.mixintests.harness.tests.TestBox;

public abstract class BridgeParentTarget<T> extends TestBox {
    @Override
    protected void box() {

    }

    protected void foo(T value) {
        throw new UnsupportedOperationException("Bridge method failed to override base implementation");
    }
}
