package com.llamalad7.mixintests.tests.mixins.fabric.accessors;

import com.llamalad7.mixintests.ap.annotations.Config;
import com.llamalad7.mixintests.ap.annotations.MixinTest;
import com.llamalad7.mixintests.ap.annotations.TestOption;
import com.llamalad7.mixintests.harness.tests.TestBox;
import com.llamalad7.mixintests.tests.targets.ExplicitDescriptorTarget;
import org.spongepowered.asm.mixin.FabricUtil;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.gen.Accessor;
import org.spongepowered.asm.mixin.gen.Invoker;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

/**
 * Descriptors must be ignored at lower compatibility versions, even if they are wrong.
 */
@MixinTest(box = ExplicitDescriptorTarget.class, fabricMixin = TestOption.ON)
public class ExplicitDescriptorsLowerCompat {
    @Config(fabricCompat = FabricUtil.COMPATIBILITY_0_17_4)
    @Mixin(ExplicitDescriptorTarget.class)
    static abstract class TheMixin extends TestBox {
        @Accessor("number:J")
        abstract int getNumber();

        @Invoker("toString(I)V")
        abstract String callToString();

        @Inject(method = "box", at = @At("HEAD"))
        private void box(CallbackInfo ci) {
            print("number: " + getNumber());
            print("toString: " + callToString());
        }
    }
}
