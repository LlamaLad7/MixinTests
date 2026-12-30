package com.llamalad7.mixintests.tests.mixins.fabric.accessors;

import com.llamalad7.mixintests.ap.annotations.MixinTest;
import com.llamalad7.mixintests.ap.annotations.TestOption;
import com.llamalad7.mixintests.harness.tests.TestBox;
import com.llamalad7.mixintests.tests.targets.ExplicitDescriptorTarget;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.gen.Invoker;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

import java.io.Serializable;

@MixinTest(box = ExplicitDescriptorTarget.class, fabricMixin = TestOption.ON, minFabricMixin = "0.17.6")
public class CoercedFactoryTypes {
    @Mixin(ExplicitDescriptorTarget.class)
    interface FactoryMixin {
        @Invoker("<init>")
        static FactoryMixin create() {
            throw new AssertionError("Implemented via Mixin");
        }
    }

    @Mixin(ExplicitDescriptorTarget.class)
    static abstract class TheMixin extends TestBox implements Serializable {
        @Invoker("<init>")
        static TestBox createBox() {
            throw new AssertionError("Implemented via Mixin");
        }

        @Invoker("<init>")
        static Serializable createInterface() {
            throw new AssertionError("Implemented via Mixin");
        }

        @Invoker
        static Object newExplicitDescriptorTarget() {
            throw new AssertionError("Implemented via Mixin");
        }

        @Inject(method = "box", at = @At("HEAD"))
        private void box(CallbackInfo ci) {
            print("createBox: " + createBox());
            print("createInterface: " + createInterface());
            print("newExplicitDescriptorTarget: " + newExplicitDescriptorTarget());
            print("FactoryMixin.create: " + FactoryMixin.create());
        }
    }
}
