package com.llamalad7.mixintests.tests.mixins.fabric.merging;

import com.llamalad7.mixintests.ap.annotations.MixinTest;
import com.llamalad7.mixintests.ap.annotations.TestOption;
import com.llamalad7.mixintests.tests.targets.BridgeChildTarget;
import com.llamalad7.mixintests.tests.targets.BridgeParentTarget;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;

// TODO: This test should succeed, but bridge methods are currently
//   erroneously renamed and thus fail to override the parent method.

/**
 * Ensure that overrides which generate bridge methods are applied
 */
@MixinTest(box = BridgeChildTarget.class, fabricMixin = TestOption.ON, minFabricMixin = "0.17.4",
        shouldFail = true /* BUG */)
public class BridgeTest {
    @Mixin(BridgeChildTarget.class)
    static abstract class TheMixin extends BridgeParentTarget<Number> {
        @Shadow
        public abstract void newFoo(Number value);
        @Override
        protected void foo(Number value) {
            newFoo(value);
        }
    }
}
