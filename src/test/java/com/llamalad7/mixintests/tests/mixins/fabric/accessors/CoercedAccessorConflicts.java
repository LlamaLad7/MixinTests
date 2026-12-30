package com.llamalad7.mixintests.tests.mixins.fabric.accessors;

import com.llamalad7.mixintests.ap.annotations.MixinTest;
import com.llamalad7.mixintests.ap.annotations.TestOption;
import com.llamalad7.mixintests.tests.targets.ExplicitDescriptorTarget;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.gen.Accessor;

@MixinTest(box = ExplicitDescriptorTarget.class, fabricMixin = TestOption.ON, minFabricMixin = "0.17.6", shouldFail = true)
public class CoercedAccessorConflicts {
    // Fields can't be overloaded in source code, so add the second one via Mixin
    @Mixin(ExplicitDescriptorTarget.class)
    static class OverloadMixin {
        private Integer field;
    }

    @Mixin(ExplicitDescriptorTarget.class)
    interface Mixin1 {
        @Accessor("field:Ljava/lang/String;")
        Object getField();
    }

    @Mixin(ExplicitDescriptorTarget.class)
    interface Mixin2 {
        @Accessor("field:Ljava/lang/Integer;")
        Object getField();
    }
}
