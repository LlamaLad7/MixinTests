package com.llamalad7.mixintests.tests.mixins.fabric.accessors;

import com.llamalad7.mixintests.ap.annotations.MixinTest;
import com.llamalad7.mixintests.ap.annotations.TestOption;
import com.llamalad7.mixintests.tests.targets.ExplicitDescriptorTarget;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.gen.Invoker;

@MixinTest(box = ExplicitDescriptorTarget.class, fabricMixin = TestOption.ON, minFabricMixin = "0.17.6", shouldFail = true)
public class ExplicitDescriptorInvalidFactoryType {
    @Mixin(ExplicitDescriptorTarget.class)
    interface TheMixin {
        @Invoker("<init>(Ljava/lang/String;J)V")
        static String create(Object field, long ignored) {
            throw new AssertionError("Implemented via Mixin");
        }
    }
}
