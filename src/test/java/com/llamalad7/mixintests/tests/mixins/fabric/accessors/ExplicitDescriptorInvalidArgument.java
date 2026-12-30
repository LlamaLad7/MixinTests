package com.llamalad7.mixintests.tests.mixins.fabric.accessors;

import com.llamalad7.mixintests.ap.annotations.MixinTest;
import com.llamalad7.mixintests.ap.annotations.TestOption;
import com.llamalad7.mixintests.tests.targets.ExplicitDescriptorTarget;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.gen.Invoker;

@MixinTest(box = ExplicitDescriptorTarget.class, fabricMixin = TestOption.ON, minFabricMixin = "0.17.6", shouldFail = true)
public class ExplicitDescriptorInvalidArgument {
    @Mixin(ExplicitDescriptorTarget.class)
    interface TheMixin {
        @Invoker("combine(Ljava/lang/String;J[[Ljava/lang/String;)Ljava/lang/String;")
        Object callCombine(Object first, long number, Integer[][] others);
    }
}
