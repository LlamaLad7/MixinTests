package com.llamalad7.mixintests.tests.mixins.fabric.accessors;

import com.llamalad7.mixintests.ap.annotations.MixinTest;
import com.llamalad7.mixintests.ap.annotations.TestOption;
import com.llamalad7.mixintests.tests.targets.ExplicitDescriptorTarget;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.gen.Invoker;

@MixinTest(box = ExplicitDescriptorTarget.class, fabricMixin = TestOption.ON, minFabricMixin = "0.17.6", shouldFail = true)
public class CoercedInvokerConflicts {
    @Mixin(ExplicitDescriptorTarget.class)
    interface Mixin1 {
        @Invoker("overloaded(Ljava/lang/String;)Ljava/lang/String;")
        String callOverloaded(Object arg);
    }

    @Mixin(ExplicitDescriptorTarget.class)
    interface Mixin2 {
        @Invoker("overloaded(Ljava/lang/Integer;)Ljava/lang/String;")
        String callOverloaded(Object arg);
    }
}
